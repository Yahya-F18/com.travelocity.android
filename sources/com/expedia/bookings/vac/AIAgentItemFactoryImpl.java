package com.expedia.bookings.vac;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.uilistitem.AIAgentEntryItem;
import com.expedia.bookings.androidcommon.uilistitem.AIAgentType;
import com.expedia.bookings.androidcommon.uilistitem.ChatGptBannerData;
import com.expedia.bookings.androidcommon.uilistitem.TnLChatBannerData;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import hg3.C32087a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: AIAgentItemFactory.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\fR\u0014\u0010\u0019\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\fR\u0014\u0010\u001b\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\f¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/vac/AIAgentItemFactoryImpl;", "Lcom/expedia/bookings/vac/AIAgentItemFactory;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlTestEvaluator", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lhg3/a;", "aiAgentHelper", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lhg3/a;)V", "", "isChatGPTBannerEnabled", "()Z", "Lcom/expedia/bookings/androidcommon/uilistitem/TnLChatBannerData;", "getTnlDataForChatBanner", "()Lcom/expedia/bookings/androidcommon/uilistitem/TnLChatBannerData;", "Lcom/expedia/bookings/androidcommon/uilistitem/AIAgentEntryItem;", "createChatGptBannerItem", "()Lcom/expedia/bookings/androidcommon/uilistitem/AIAgentEntryItem;", "createRomieEntryItem", "createAiAgentEntryItem", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lhg3/a;", "isVrbexChatGptOn", "isChatGPTOn", "getRomieEntryIsShownOnHomePage", "romieEntryIsShownOnHomePage", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class AIAgentItemFactoryImpl implements AIAgentItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final C32087a aiAgentHelper;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final TnLEvaluator tnlTestEvaluator;

    public AIAgentItemFactoryImpl(@NotNull TnLEvaluator tnlTestEvaluator, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull C32087a aiAgentHelper) {
        Intrinsics.checkNotNullParameter(tnlTestEvaluator, "tnlTestEvaluator");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(aiAgentHelper, "aiAgentHelper");
        this.tnlTestEvaluator = tnlTestEvaluator;
        this.pointOfSaleSource = pointOfSaleSource;
        this.aiAgentHelper = aiAgentHelper;
    }

    private final boolean getRomieEntryIsShownOnHomePage() {
        return (TnLEvaluator.DefaultImpls.isVariant$default(this.tnlTestEvaluator, TnLMVTValue.ROMIE_BANNER_VARIANTS, false, 2, null) || TnLEvaluator.DefaultImpls.isVariant$default(this.tnlTestEvaluator, TnLMVTValue.ROMIE_HOMEPAGE_HCOM, false, 2, null)) && this.aiAgentHelper.m95005f();
    }

    private final TnLChatBannerData getTnlDataForChatBanner() {
        TnLEvaluator tnLEvaluator = this.tnlTestEvaluator;
        TnLMVTValue tnLMVTValue = TnLMVTValue.ROMIE_BANNER_VARIANTS;
        return new TnLChatBannerData(TnLEvaluator.DefaultImpls.isControl$default(tnLEvaluator, tnLMVTValue, false, 2, null), TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnlTestEvaluator, tnLMVTValue, false, 2, null), TnLEvaluator.DefaultImpls.isVariantTwo$default(this.tnlTestEvaluator, tnLMVTValue, false, 2, null), TnLEvaluator.DefaultImpls.isVariantNth$default(this.tnlTestEvaluator, tnLMVTValue, 3, false, 4, null));
    }

    private final boolean isChatGPTBannerEnabled() {
        return isChatGPTOn() || isVrbexChatGptOn();
    }

    private final boolean isChatGPTOn() {
        if (this.tnlTestEvaluator.isVariant(TnLMVTValue.CHATGPT_ANDROID, true) || this.tnlTestEvaluator.isVariant(TnLMVTValue.CHATGPT_HCOM_ANDROID, true)) {
            String localeIdentifier = this.pointOfSaleSource.getPointOfSale().getLocaleIdentifier();
            Intrinsics.checkNotNullExpressionValue(localeIdentifier, "getLocaleIdentifier(...)");
            if (StringsKt.m130301U(localeIdentifier, "en", false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    private final boolean isVrbexChatGptOn() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnlTestEvaluator, TnLMVTValue.VRBEX_APP_HOME_CHATGPT_MODAL_ANDROID, false, 2, null);
    }

    @Override // com.expedia.bookings.vac.AIAgentItemFactory
    public AIAgentEntryItem createAiAgentEntryItem() {
        if (this.aiAgentHelper.m95001b() || this.aiAgentHelper.m95000a()) {
            return new AIAgentEntryItem(null, null, AIAgentType.AI_AGENT, null, null, 27, null);
        }
        return null;
    }

    @Override // com.expedia.bookings.vac.AIAgentItemFactory
    public AIAgentEntryItem createChatGptBannerItem() {
        if (isChatGPTBannerEnabled()) {
            return new AIAgentEntryItem(null, null, AIAgentType.CHAT_GPT, null, new ChatGptBannerData(this.tnlTestEvaluator.isVariant(TnLMVTValue.CHATGPT_HCOM_ANDROID, false)), 11, null);
        }
        return null;
    }

    @Override // com.expedia.bookings.vac.AIAgentItemFactory
    public AIAgentEntryItem createRomieEntryItem() {
        if (getRomieEntryIsShownOnHomePage()) {
            return new AIAgentEntryItem(null, null, AIAgentType.ROMIE, getTnlDataForChatBanner(), null, 19, null);
        }
        return null;
    }
}
