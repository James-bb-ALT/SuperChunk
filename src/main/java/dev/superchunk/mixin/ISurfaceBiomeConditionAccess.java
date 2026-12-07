package dev.superchunk.mixin;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.SurfaceRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.List;

/**
 * Accessor for the package-private {@code SurfaceRules.BiomeConditionSource} (used by
 * {@code SurfaceRuleNormalizer}).
 *
 * <p>POR CONFIRMAR: the record-component name {@code "biomeKeys"} was not confirmed in any source
 * file read for this slice (no local file names it, and no mappings jar is present on this VM).
 * It is the component name in vanilla 1.20.1's {@code BiomeConditionSource} record as far as the
 * port could establish — the class holds a single {@code List<ResourceKey<Biome>>} field, which
 * the normalizer's reflective fallback reads by type instead of by name. If the Mixin annotation
 * processor rejects this name at build time on Windows, the accessor must be corrected to the
 * real component name; the build fails fast (the game does not boot with a wrong accessor), so
 * this cannot silently misbehave. The standalone regression test does not depend on this name:
 * with mixins not applied it uses the reflective fallback.
 */
@Mixin(targets = "net.minecraft.world.level.levelgen.SurfaceRules$BiomeConditionSource")
public interface ISurfaceBiomeConditionAccess {

    @Accessor("biomeKeys")
    List<ResourceKey<Biome>> superchunk$biomeKeys();
}
