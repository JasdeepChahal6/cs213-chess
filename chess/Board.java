package chess;

import java.util.ArrayList;

public class Board {
    
    private Piece[][] board;

    public int enPassantFile = -1;
    public int enPassantRank = -1;

    public boolean whiteKingMoved = false;
    public boolean blackKingMoved = false;
    public boolean whiteRookAMoved = false;
    public boolean whiteRookHMoved = false; 
    public boolean blackRookAMoved = false;
    public boolean blackRookHMoved = false;

    public Board() {
        board = new Piece [8][8];
    }

    public Piece get(int file, int rank) {
        if(!inBounds(file, rank)){
            return null;
        }
        return board[file][rank];
    }

    public void set(int file, int rank, Piece p) {
        if (!inBounds(file, rank)){
            return;
        }
        board[file][rank] = p;
    }

    public void remove(int file, int rank) {
        if (!inBounds(file, rank)){
            return;
        }
        board[file][rank] = null;
    }

    public boolean inBounds(int file, int rank) {
        return file >= 0 && file < 8 && rank >= 0 && rank < 8;
    }


    public void init() {
    board = new Piece[8][8];
    enPassantFile = -1;
    enPassantRank = -1;
    whiteKingMoved = false;
    blackKingMoved = false;
    whiteRookAMoved = false;
    whiteRookHMoved = false;
    blackRookAMoved = false;
    blackRookHMoved = false;

    set(0, 0, new Piece(ReturnPiece.PieceType.WR, Chess.Player.white));
    set(1, 0, new Piece(ReturnPiece.PieceType.WN, Chess.Player.white));
    set(2, 0, new Piece(ReturnPiece.PieceType.WB, Chess.Player.white));
    set(3, 0, new Piece(ReturnPiece.PieceType.WQ, Chess.Player.white));
    set(4, 0, new Piece(ReturnPiece.PieceType.WK, Chess.Player.white));
    set(5, 0, new Piece(ReturnPiece.PieceType.WB, Chess.Player.white));
    set(6, 0, new Piece(ReturnPiece.PieceType.WN, Chess.Player.white));
    set(7, 0, new Piece(ReturnPiece.PieceType.WR, Chess.Player.white));

    for (int i= 0; i< 8; i++) {
        set(i, 1, new Piece(ReturnPiece.PieceType.WP, Chess.Player.white));
    }

    for (int i= 0; i< 8; i++) {
        set(i, 6, new Piece(ReturnPiece.PieceType.BP, Chess.Player.black));
    }

    set(0, 7, new Piece(ReturnPiece.PieceType.BR, Chess.Player.black));
    set(1, 7, new Piece(ReturnPiece.PieceType.BN, Chess.Player.black));
    set(2, 7, new Piece(ReturnPiece.PieceType.BB, Chess.Player.black));
    set(3, 7, new Piece(ReturnPiece.PieceType.BQ, Chess.Player.black));
    set(4, 7, new Piece(ReturnPiece.PieceType.BK, Chess.Player.black));
    set(5, 7, new Piece(ReturnPiece.PieceType.BB, Chess.Player.black));
    set(6, 7, new Piece(ReturnPiece.PieceType.BN, Chess.Player.black));
    set(7, 7, new Piece(ReturnPiece.PieceType.BR, Chess.Player.black));
    }

    public int[] findKing(Chess.Player player) {
        ReturnPiece.PieceType kingType = (player == Chess.Player.white) ? ReturnPiece.PieceType.WK : ReturnPiece.PieceType.BK;
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                Piece p = board[i][j];
                if (p != null && p.type == kingType) {
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }

    public boolean isUnderAttack(int file, int rank, Chess.Player defender) {
        Chess.Player attacker = (defender == Chess.Player.white) ? Chess.Player.black : Chess.Player.white;
        for(int i = 0; i < 8; i++) {
            for(int j = 0; j < 8; j++){
                Piece p = board[i][j];
                if(p != null && p.player == attacker){
                    ArrayList<int[]> moves = Move.getRawMoves(this, p, i, j);
                    for(int[] m : moves){
                        if(m[0] == file && m[1] == rank){
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public boolean isInCheck(Chess.Player player) {
        int[] kingPos = findKing(player);
        if (kingPos == null) {
            return false;
        }
        return isUnderAttack(kingPos[0], kingPos[1], player);
    }

    public boolean hasLegalMoves(Chess.Player player) {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                Piece p = board[i][j];
                if (p != null && p.player == player) {
                    ArrayList<int[]> moves = Move.getLegalMoves(this, p, i, j);
                    if (!moves.isEmpty()) return true;
                }
            }
        }
        return false;
    }

    public ArrayList<ReturnPiece> toReturnPieces() {
        ArrayList<ReturnPiece> pieces = new ArrayList<>();
        for (int i= 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                Piece p = board[i][j];
                if (p != null) {
                    ReturnPiece rp = new ReturnPiece();
                    rp.pieceType = p.type;
                    rp.pieceFile = ReturnPiece.PieceFile.values()[i];
                    rp.pieceRank = j + 1;
                    pieces.add(rp);
                }
            }
        }
        return pieces;
    }

    public Board copy() {
        Board b = new Board();
        for (int i= 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (board[i][j] != null) {
                    b.board[i][j] = board[i][j].copy();
                }
            }
        }
        b.enPassantFile = this.enPassantFile;
        b.enPassantRank = this.enPassantRank;
        b.whiteKingMoved = this.whiteKingMoved;
        b.blackKingMoved = this.blackKingMoved;
        b.whiteRookAMoved = this.whiteRookAMoved;
        b.whiteRookHMoved = this.whiteRookHMoved;
        b.blackRookAMoved = this.blackRookAMoved;
        b.blackRookHMoved = this.blackRookHMoved;
        return b;
    }

}
