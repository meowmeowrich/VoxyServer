# Lumen Architecture Design

Lumen is a high-performance LOD (Level of Detail) terrain rendering mod for Minecraft Fabric 1.21.10. It is designed from scratch to provide extremely far terrain rendering while maintaining server stability and compatibility.

## Core Components

### 1. Common Layer (`me.jules.lumen`)
- **Networking:** Uses Fabric's `PayloadTypeRegistry` and `CustomPayload` for efficient S2C communication.
- **Data Structures:**
    - `LODPayload`: Record for transmitting chunk LOD data.
    - `VoxelPalette`: Efficient storage for block states.

### 2. Server Component (`me.jules.lumen.server`)
- **LOD Generator:** Async processing of chunks using a dedicated thread pool to avoid server lag.
- **LOD Store:** Centralized storage for generated LOD data.
- **Hooks:** Listens to `ServerChunkEvents.CHUNK_LOAD` to trigger LOD generation.

### 3. Client Component (`me.jules.lumen.client`)
- **LOD Receiver:** Handles incoming LOD packets and maintains a local cache.
- **Lumen Renderer:** A custom voxel renderer that hooks into `WorldRenderEvents.AFTER_ENTITIES`. It renders distant terrain using basic voxels when chunks are outside the normal render distance (>128 blocks).

### 4. Compatibility (`me.jules.lumen.compat`)
- **Chunky Integration:** Detects Chunky and provides hooks for automated LOD generation during pre-generation tasks.

## Design Decisions
- **Strict Separation:** No client classes are ever referenced in server-side code.
- **Async Processing:** All LOD generation happens off the main server thread.
- **Memory Management:** LODs are only rendered when far away to minimize performance impact.
- **Vanilla Integration:** Layers on top of vanilla rendering without replacing core systems.

## Future Opportunities
- **Octree Integration:** Implement full hierarchical LODs for even better performance at extreme distances.
- **SSAO & Shaders:** Add screen-space ambient occlusion for better depth perception of LOD terrain.
- **Compressed Storage:** Implement ZSTD compression for the server-side LOD store.
