package me.jules.lumen.network;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

public record LODPayload(BlockPos pos, int level, byte[] data) implements CustomPayload {
    public static final Id<LODPayload> ID = new Id<>(Identifier.of("lumen", "lod_data"));
    public static final PacketCodec<RegistryByteBuf, LODPayload> CODEC = PacketCodec.tuple(
            BlockPos.PACKET_CODEC, LODPayload::pos,
            PacketCodecs.VAR_INT, LODPayload::level,
            PacketCodecs.BYTE_ARRAY, LODPayload::data,
            LODPayload::new
    );
    @Override
    public Id<? extends CustomPayload> getId() { return ID; }
}
