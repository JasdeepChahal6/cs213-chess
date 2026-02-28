package chess;

import java.util.ArrayList;

public class Move {

    public static ArrayList<int[]> getRawMoves(Board board, Piece piece, int file, int rank) {
        ArrayList<int[]> moves = new ArrayList<>();

        if (piece.isPawn())   addPawnMoves(board, piece, file, rank, moves);
        if (piece.isRook())   addRookMoves(board, piece, file, rank, moves);
        if (piece.isKnight()) addKnightMoves(board, piece, file, rank, moves);
        if (piece.isBishop()) addBishopMoves(board, piece, file, rank, moves);
        if (piece.isQueen())  addQueenMoves(board, piece, file, rank, moves);
        if (piece.isKing())   addKingMoves(board, piece, file, rank, moves);

        return moves;
    }

    public static ArrayList<int[]> getLegalMoves(Board board, Piece piece, int file, int rank) {
        ArrayList<int[]> raw = getRawMoves(board, piece, file, rank);
        ArrayList<int[]> legal = new ArrayList<>();

        for (int[] move : raw) {
            Board copy = board.copy();
            applyMove(copy, file, rank, move[0], move[1], null);
            if (!copy.isInCheck(piece.player)) {
                legal.add(move);
            }
        }

        if (piece.isKing()) {
            addCastlingMoves(board, piece, file, rank, legal);
        }

        return legal;
    }

    private static void addPawnMoves(Board board, Piece piece, int file, int rank, ArrayList<int[]> moves) {
        int dir = piece.isWhite() ? 1 : -1;
        int startRank = piece.isWhite() ? 1 : 6;

        int nr = rank + dir;
        if (board.inBounds(file, nr) && board.get(file, nr) == null) {
            moves.add(new int[]{file, nr});
            if (rank == startRank) {
                int nr2 = rank + 2 * dir;
                if (board.get(file, nr2) == null) {
                    moves.add(new int[]{file, nr2});
                }
            }
        }

        for (int df : new int[]{-1, 1}) {
            int nf = file + df;
            if (board.inBounds(nf, nr)) {
                Piece target = board.get(nf, nr);
                if (target != null && target.player != piece.player) {
                    moves.add(new int[]{nf, nr});
                }
                if (board.enPassantFile == nf && board.enPassantRank == nr) {
                    moves.add(new int[]{nf, nr});
                }
            }
        }
    }

    private static void addRookMoves(Board board, Piece piece, int file, int rank, ArrayList<int[]> moves) {
        // right
        for (int f = file + 1; f < 8; f++) {
            Piece target = board.get(f, rank);
            if (target == null) {
                moves.add(new int[]{f, rank});
            } else {
                if (target.player != piece.player) {
                    moves.add(new int[]{f, rank});
                }
                break;
            }
        }
        // left
        for (int f = file - 1; f >= 0; f--) {
            Piece target = board.get(f, rank);
            if (target == null) {
                moves.add(new int[]{f, rank});
            } else {
                if (target.player != piece.player) {
                    moves.add(new int[]{f, rank});
                }
                break;
            }
        }
        // up
        for (int r = rank + 1; r < 8; r++) {
            Piece target = board.get(file, r);
            if (target == null) {
                moves.add(new int[]{file, r});
            } else {
                if (target.player != piece.player) {
                    moves.add(new int[]{file, r});
                }
                break;
            }
        }
        // down
        for (int r = rank - 1; r >= 0; r--) {
            Piece target = board.get(file, r);
            if (target == null) {
                moves.add(new int[]{file, r});
            } else {
                if (target.player != piece.player) {
                    moves.add(new int[]{file, r});
                }
                break;
            }
        }
    }

    private static void addBishopMoves(Board board, Piece piece, int file, int rank, ArrayList<int[]> moves) {
        // up-right
        for (int i = 1; file + i < 8 && rank + i < 8; i++) {
            Piece target = board.get(file + i, rank + i);
            if (target == null) {
                moves.add(new int[]{file + i, rank + i});
            } else {
                if (target.player != piece.player) {
                    moves.add(new int[]{file + i, rank + i});
                }
                break;
            }
        }
        // up-left
        for (int i = 1; file - i >= 0 && rank + i < 8; i++) {
            Piece target = board.get(file - i, rank + i);
            if (target == null) {
                moves.add(new int[]{file - i, rank + i});
            } else {
                if (target.player != piece.player) {
                    moves.add(new int[]{file - i, rank + i});
                }
                break;
            }
        }
        // down-right
        for (int i = 1; file + i < 8 && rank - i >= 0; i++) {
            Piece target = board.get(file + i, rank - i);
            if (target == null) {
                moves.add(new int[]{file + i, rank - i});
            } else {
                if (target.player != piece.player) {
                    moves.add(new int[]{file + i, rank - i});
                }
                break;
            }
        }
        // down-left
        for (int i = 1; file - i >= 0 && rank - i >= 0; i++) {
            Piece target = board.get(file - i, rank - i);
            if (target == null) {
                moves.add(new int[]{file - i, rank - i});
            } else {
                if (target.player != piece.player) {
                    moves.add(new int[]{file - i, rank - i});
                }
                break;
            }
        }
    }

    private static void addQueenMoves(Board board, Piece piece, int file, int rank, ArrayList<int[]> moves) {
        addRookMoves(board, piece, file, rank, moves);
        addBishopMoves(board, piece, file, rank, moves);
    }

    private static void addKnightMoves(Board board, Piece piece, int file, int rank, ArrayList<int[]> moves) {
        int[][] offsets = {{2,1},{2,-1},{-2,1},{-2,-1},{1,2},{1,-2},{-1,2},{-1,-2}};
        for (int[] off : offsets) {
            int nf = file + off[0];
            int nr = rank + off[1];
            if (board.inBounds(nf, nr)) {
                Piece target = board.get(nf, nr);
                if (target == null || target.player != piece.player) {
                    moves.add(new int[]{nf, nr});
                }
            }
        }
    }

    private static void addKingMoves(Board board, Piece piece, int file, int rank, ArrayList<int[]> moves) {
        for (int df = -1; df <= 1; df++) {
            for (int dr = -1; dr <= 1; dr++) {
                if (df == 0 && dr == 0) continue;
                int nf = file + df;
                int nr = rank + dr;
                if (board.inBounds(nf, nr)) {
                    Piece target = board.get(nf, nr);
                    if (target == null || target.player != piece.player) {
                        moves.add(new int[]{nf, nr});
                    }
                }
            }
        }
    }

    private static void addCastlingMoves(Board board, Piece piece, int file, int rank, ArrayList<int[]> legal) {
        if (piece.isWhite()) {
            if (!board.whiteKingMoved && !board.isInCheck(Chess.Player.white)) {
                if (!board.whiteRookHMoved &&
                    board.get(5, 0) == null && board.get(6, 0) == null &&
                    !board.isUnderAttack(5, 0, Chess.Player.white) &&
                    !board.isUnderAttack(6, 0, Chess.Player.white)) {
                    legal.add(new int[]{6, 0});
                }
                if (!board.whiteRookAMoved &&
                    board.get(1, 0) == null && board.get(2, 0) == null && board.get(3, 0) == null &&
                    !board.isUnderAttack(2, 0, Chess.Player.white) &&
                    !board.isUnderAttack(3, 0, Chess.Player.white)) {
                    legal.add(new int[]{2, 0});
                }
            }
        } else {
            if (!board.blackKingMoved && !board.isInCheck(Chess.Player.black)) {
                if (!board.blackRookHMoved &&
                    board.get(5, 7) == null && board.get(6, 7) == null &&
                    !board.isUnderAttack(5, 7, Chess.Player.black) &&
                    !board.isUnderAttack(6, 7, Chess.Player.black)) {
                    legal.add(new int[]{6, 7});
                }
                if (!board.blackRookAMoved &&
                    board.get(1, 7) == null && board.get(2, 7) == null && board.get(3, 7) == null &&
                    !board.isUnderAttack(2, 7, Chess.Player.black) &&
                    !board.isUnderAttack(3, 7, Chess.Player.black)) {
                    legal.add(new int[]{2, 7});
                }
            }
        }
    }

    public static void applyMove(Board board, int fromFile, int fromRank,
                                  int toFile, int toRank, String promotionType) {
        Piece piece = board.get(fromFile, fromRank);
        if (piece == null) return;

        int prevEPFile = board.enPassantFile;
        int prevEPRank = board.enPassantRank;
        board.enPassantFile = -1;
        board.enPassantRank = -1;

        if (piece.isPawn() && toFile == prevEPFile && toRank == prevEPRank) {
            int capturedRank = piece.isWhite() ? toRank - 1 : toRank + 1;
            board.remove(toFile, capturedRank);
        }

        if (piece.isPawn() && Math.abs(toRank - fromRank) == 2) {
            board.enPassantFile = toFile;
            board.enPassantRank = (fromRank + toRank) / 2;
        }

        if (piece.isKing()) {
            if (piece.isWhite()) board.whiteKingMoved = true;
            else board.blackKingMoved = true;

            int df = toFile - fromFile;
            if (Math.abs(df) == 2) {
                if (df == 2) {
                    Piece rook = board.get(7, fromRank);
                    board.set(5, fromRank, rook);
                    board.remove(7, fromRank);
                } else {
                    Piece rook = board.get(0, fromRank);
                    board.set(3, fromRank, rook);
                    board.remove(0, fromRank);
                }
            }
        }

        if (piece.isRook()) {
            if (fromFile == 0 && fromRank == 0) board.whiteRookAMoved = true;
            if (fromFile == 7 && fromRank == 0) board.whiteRookHMoved = true;
            if (fromFile == 0 && fromRank == 7) board.blackRookAMoved = true;
            if (fromFile == 7 && fromRank == 7) board.blackRookHMoved = true;
        }

        board.remove(fromFile, fromRank);
        board.set(toFile, toRank, piece);

        if (piece.isPawn()) {
            boolean whitePromo = piece.isWhite() && toRank == 7;
            boolean blackPromo = !piece.isWhite() && toRank == 0;
            if (whitePromo || blackPromo) {
                if (promotionType == null || promotionType.equals("Q")) {
                    piece.type = piece.isWhite() ? ReturnPiece.PieceType.WQ : ReturnPiece.PieceType.BQ;
                } else if (promotionType.equals("R")) {
                    piece.type = piece.isWhite() ? ReturnPiece.PieceType.WR : ReturnPiece.PieceType.BR;
                } else if (promotionType.equals("B")) {
                    piece.type = piece.isWhite() ? ReturnPiece.PieceType.WB : ReturnPiece.PieceType.BB;
                } else {
                    piece.type = piece.isWhite() ? ReturnPiece.PieceType.WN : ReturnPiece.PieceType.BN;
                }
            }
        }
    }
}