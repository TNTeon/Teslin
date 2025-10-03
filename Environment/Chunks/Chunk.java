package Environment.Chunks;

import java.awt.Point;

public class Chunk {
    protected Point chunkLocation;
    protected String description;

    public Chunk(Point chunkLocation, String description) {
        this.chunkLocation = chunkLocation;
        this.description = description;
    }
}
