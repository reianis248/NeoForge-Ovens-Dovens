package net.boundeddev.ovens_dovens.common.data.providers.lang;

import net.boundeddev.ovens_dovens.OvensDovens;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class DovensEnglishLanguageProvider extends LanguageProvider {
    @Override protected void addTranslations() {

    }

    public DovensEnglishLanguageProvider(PackOutput output, String locale) {
        super(output, OvensDovens.MOD_ID, locale);
    }
}
