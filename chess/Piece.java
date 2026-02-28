package chess;

public class Piece {
    public ReturnPiece.PieceType type;
    public Chess.Player player;

    public Piece(ReturnPiece.PieceType type, Chess.Player player) {
        this.type = type;
        this.player = player;
    }

    public Piece copy() {
        return new Piece(this.type, this.player);
    }

    public boolean isWhite() {
        return player == Chess.Player.white; 
    }
    public boolean isPawn() { 
        return type == ReturnPiece.PieceType.WP || type == ReturnPiece.PieceType.BP; 
    }
    public boolean isKing() { 
        return type == ReturnPiece.PieceType.WK || type == ReturnPiece.PieceType.BK; 
    }
    public boolean isRook() { 
        return type == ReturnPiece.PieceType.WR || type == ReturnPiece.PieceType.BR; 
    }
    public boolean isKnight() { 
        return type == ReturnPiece.PieceType.WN || type == ReturnPiece.PieceType.BN; 
    }
    public boolean isBishop() { 
        return type == ReturnPiece.PieceType.WB || type == ReturnPiece.PieceType.BB; 
    }
    public boolean isQueen() { 
        return type == ReturnPiece.PieceType.WQ || type == ReturnPiece.PieceType.BQ; 
    }
}