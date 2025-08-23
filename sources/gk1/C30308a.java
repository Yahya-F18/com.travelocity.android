package gk1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesSpannableText;
import p378kc.AffiliatesText;

/* compiled from: FieldErrorsParser.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lgk1/a;", "", "<init>", "()V", "", "Lkc/to$a;", "errorsList", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/lang/String;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gk1.a */
/* loaded from: classes18.dex */
public final class C30308a {
    @NotNull
    /* renamed from: a */
    public final String m90563a(@NotNull List<AffiliatesSpannableText.InlineContent> errorsList) {
        Intrinsics.checkNotNullParameter(errorsList, "errorsList");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = errorsList.iterator();
        while (it.hasNext()) {
            AffiliatesText affiliatesText = ((AffiliatesSpannableText.InlineContent) it.next()).getAffiliatesText();
            String text = affiliatesText != null ? affiliatesText.getText() : null;
            if (text != null) {
                arrayList.add(text);
            }
        }
        return CollectionsKt.m123302E0(arrayList, ",", null, null, 0, null, null, 62, null);
    }
}
