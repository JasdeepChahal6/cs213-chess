// JASDEEP CHAHAL , FATOU NDOYE 
package chess;

import java.util.ArrayList;

public class Chess {

		private static Board board;
		private static Player cPlayer;
        enum Player { white, black }
    
	/**
	 * Plays the next move for whichever player has the turn.
	 * 
	 * @param move String for next move, e.g. "a2 a3"
	 * 
	 * @return A ReturnPlay instance that contains the result of the move.
	 *         See the section "The Chess class" in the assignment description for details of
	 *         the contents of the returned ReturnPlay instance.
	 */
	public static ReturnPlay play(String move) {

		/* FILL IN THIS METHOD */
		move = move.trim();

        ReturnPlay result = new ReturnPlay();

        // Handle resign
        if (move.equals("resign")) {
            result.piecesOnBoard = board.toReturnPieces();
            result.message = (cPlayer == Player.white)
                ? ReturnPlay.Message.RESIGN_BLACK_WINS
                : ReturnPlay.Message.RESIGN_WHITE_WINS;
            return result;
        }

        // Parse tokens
        String[] tokens = move.split("\\s+");
        if (tokens.length < 2) {
            result.piecesOnBoard = board.toReturnPieces();
            result.message = ReturnPlay.Message.ILLEGAL_MOVE;
            return result;
        }

        String fromStr = tokens[0];
        String toStr   = tokens[1];

        // Check for draw? or promotion piece in remaining tokens
        boolean drawRequest = false;
        String promotionPiece = null;
        for (int i = 2; i < tokens.length; i++) {
            if (tokens[i].equals("draw?")) {
                drawRequest = true;
            } else if (tokens[i].matches("[QRBN]")) {
                promotionPiece = tokens[i];
            }
        }

        // Parse from/to squares
        int fromFile = parseFile(fromStr.charAt(0));
        int fromRank = parseRank(fromStr.charAt(1));
        int toFile   = parseFile(toStr.charAt(0));
        int toRank   = parseRank(toStr.charAt(1));

        if (fromFile < 0 || fromRank < 0 || toFile < 0 || toRank < 0) {
            result.piecesOnBoard = board.toReturnPieces();
            result.message = ReturnPlay.Message.ILLEGAL_MOVE;
            return result;
        }

        // Get piece at from square — must belong to current player
        Piece piece = board.get(fromFile, fromRank);
        if (piece == null || piece.player != cPlayer) {
            result.piecesOnBoard = board.toReturnPieces();
            result.message = ReturnPlay.Message.ILLEGAL_MOVE;
            return result;
        }

        // Check if target square is in legal moves
        ArrayList<int[]> legalMoves = Move.getLegalMoves(board, piece, fromFile, fromRank);
        boolean isLegal = false;
        for (int[] m : legalMoves) {
            if (m[0] == toFile && m[1] == toRank) {
                isLegal = true;
                break;
            }
        }

        if (!isLegal) {
            result.piecesOnBoard = board.toReturnPieces();
            result.message = ReturnPlay.Message.ILLEGAL_MOVE;
            return result;
        }

        // Apply the move
        Move.applyMove(board, fromFile, fromRank, toFile, toRank, promotionPiece);

        // Switch player
        cPlayer = (cPlayer == Player.white) ? Player.black : Player.white;

        // Handle draw
        if (drawRequest) {
            result.piecesOnBoard = board.toReturnPieces();
            result.message = ReturnPlay.Message.DRAW;
            return result;
        }

        // Check for check or checkmate on the opponent
        if (board.isInCheck(cPlayer)) {
            if (!board.hasLegalMoves(cPlayer)) {
                result.piecesOnBoard = board.toReturnPieces();
                result.message = (cPlayer == Player.black)
                    ? ReturnPlay.Message.CHECKMATE_WHITE_WINS
                    : ReturnPlay.Message.CHECKMATE_BLACK_WINS;
                return result;
            }
            result.piecesOnBoard = board.toReturnPieces();
            result.message = ReturnPlay.Message.CHECK;
            return result;
        }

        // Normal legal move
        result.piecesOnBoard = board.toReturnPieces();
        result.message = null;
        return result;
		
		/* FOLLOWING LINE IS A PLACEHOLDER TO MAKE COMPILER HAPPY */
		/* WHEN YOU FILL IN THIS METHOD, YOU NEED TO RETURN A ReturnPlay OBJECT */
		
	}
	
	
	/**
	 * This method should reset the game, and start from scratch.
	 */
	public static void start() {
		/* FILL IN THIS METHOD */
		board = new Board();
		board.init();
		cPlayer = Player.white;
	}
	
	private static int parseFile(char c) {
        if (c >= 'a' && c <= 'h') return c - 'a';
        return -1;
    }

    private static int parseRank(char c) {
        if (c >= '1' && c <= '8') return c - '1';
        return -1;
    }
}