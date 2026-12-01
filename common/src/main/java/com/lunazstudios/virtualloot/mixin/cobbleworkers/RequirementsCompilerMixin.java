package com.lunazstudios.virtualloot.mixin.cobbleworkers;

import accieo.cobbleworkers.job.definition.CompiledRequirements;
import accieo.cobbleworkers.job.definition.Requirements;
import accieo.cobbleworkers.job.serialization.RequirementsCompiler;
import com.lunazstudios.virtualloot.integration.cobbleworkers.CobbleworkersPokemonRequirements;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = RequirementsCompiler.class, remap = false)
abstract class RequirementsCompilerMixin {
    @Inject(method = "compile", at = @At("RETURN"))
    private void virtualloot$rememberRequirements(String jobId, Requirements original, CallbackInfoReturnable<CompiledRequirements> cir) {
        CobbleworkersPokemonRequirements.remember(cir.getReturnValue(), original);
    }
}
