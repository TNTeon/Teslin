package Environment.Map;


import java.util.ArrayList;

import Environment.Chunks.Chunk;

public class BaseMap {
    Chunk[][] mapGrid;

    public BaseMap(int width, int height) {
        mapGrid = new Chunk[width][height];
    }
}
