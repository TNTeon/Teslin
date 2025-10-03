package Environment.Chunks.Outdoor;

import java.awt.Point;

import Environment.Chunks.Chunk;

public class OutsideChunk extends Chunk {
    
    protected String weatherCondition;

    public OutsideChunk(Point chunkLocation, String description) {
        super(chunkLocation, description);
    }
    
}