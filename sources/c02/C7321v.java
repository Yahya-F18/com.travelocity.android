package c02;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsGraphicText;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;

/* compiled from: splitEgdsGraphicText.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lge/c4;", "egdsGraphicText", "", "delimiter", "Lkotlin/Pair;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lge/c4;C)Lkotlin/Pair;", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c02.v */
/* loaded from: classes19.dex */
public final class C7321v {
    @NotNull
    /* renamed from: a */
    public static final Pair<EgdsGraphicText, EgdsGraphicText> m30876a(@NotNull EgdsGraphicText egdsGraphicText, char c14) {
        String str;
        Intrinsics.checkNotNullParameter(egdsGraphicText, "egdsGraphicText");
        String text = egdsGraphicText.getText();
        String strJ1 = StringsKt.m130332j1(text, c14, text);
        String strB1 = StringsKt.m130316b1(text, c14, "");
        if (strB1.length() <= 0) {
            strB1 = null;
        }
        if (strB1 != null) {
            str = c14 + strB1;
        } else {
            str = null;
        }
        return TuplesKt.m122991a(EgdsGraphicText.m87410b(egdsGraphicText, strJ1, null, str == null ? egdsGraphicText.m87414e() : null, 2, null), str != null ? EgdsGraphicText.m87410b(egdsGraphicText, str, EgdsGraphicText.Graphic.m87415b(egdsGraphicText.getGraphic(), null, new UIGraphicFragment("", null, null, null), 1, null), null, 4, null) : null);
    }

    /* renamed from: b */
    public static /* synthetic */ Pair m30877b(EgdsGraphicText egdsGraphicText, char c14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            c14 = '(';
        }
        return m30876a(egdsGraphicText, c14);
    }
}
