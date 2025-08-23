package c02;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsPlainText;
import ge.EgdsSpannableText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: addSpaceBetweenContent.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m122960d2 = {"Lge/n7;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lge/n7;)Lge/n7;", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c02.a */
/* loaded from: classes19.dex */
public final class C7300a {
    @NotNull
    /* renamed from: a */
    public static final EgdsSpannableText m30769a(@NotNull EgdsSpannableText egdsSpannableText) {
        Intrinsics.checkNotNullParameter(egdsSpannableText, "<this>");
        EgdsPlainText egdsPlainText = new EgdsPlainText(" ", null);
        List<EgdsSpannableText.Content> listM87960c = egdsSpannableText.m87960c();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM87960c.iterator();
        while (it.hasNext()) {
            EgdsPlainText egdsPlainText2 = egdsPlainText;
            C41068k.m123544E(arrayList, C41063f.m123530q((EgdsSpannableText.Content) it.next(), new EgdsSpannableText.Content("", null, null, egdsPlainText2, null, null, null, null, null)));
            egdsPlainText = egdsPlainText2;
        }
        EgdsPlainText egdsPlainText3 = egdsPlainText;
        List listN0 = CollectionsKt.m123345n0(arrayList, 1);
        List<EgdsSpannableText.InlineContent> listM87961d = egdsSpannableText.m87961d();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it4 = listM87961d.iterator();
        while (it4.hasNext()) {
            EgdsPlainText egdsPlainText4 = egdsPlainText3;
            egdsPlainText3 = egdsPlainText4;
            C41068k.m123544E(arrayList2, C41063f.m123530q((EgdsSpannableText.InlineContent) it4.next(), new EgdsSpannableText.InlineContent("", null, egdsPlainText4, null, null, null, null)));
        }
        return EgdsSpannableText.m87958b(egdsSpannableText, listN0, CollectionsKt.m123345n0(arrayList2, 1), null, 4, null);
    }
}
