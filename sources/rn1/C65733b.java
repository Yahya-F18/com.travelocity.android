package rn1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsPlainText;
import ge.EgdsSpannableText;
import ge.EgdsStylizedText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ki.EGDSSpannableText;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PartialBurnEgdsExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\n\u001a\u00020\u0007*\u00020\u0005¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lki/f;", "Lge/n7;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lki/f;)Lge/n7;", "", "Lki/f$a;", "inlineContent", "Lge/n7$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/util/List;", "b", "(Lki/f$a;)Lge/n7$b;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rn1.b */
/* loaded from: classes18.dex */
public final class C65733b {
    /* renamed from: a */
    public static final List<EgdsSpannableText.InlineContent> m206036a(List<EGDSSpannableText.InlineContent> list) {
        List<EGDSSpannableText.InlineContent> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(m206037b((EGDSSpannableText.InlineContent) it.next()));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: b */
    public static final EgdsSpannableText.InlineContent m206037b(@NotNull EGDSSpannableText.InlineContent inlineContent) {
        Intrinsics.checkNotNullParameter(inlineContent, "<this>");
        String str = inlineContent.get__typename();
        EgdsPlainText egdsPlainText = inlineContent.getEgdsPlainText();
        EgdsStylizedText egdsStylizedText = inlineContent.getEgdsStylizedText();
        return new EgdsSpannableText.InlineContent(str, inlineContent.getEgdsGraphicText(), egdsPlainText, inlineContent.getEgdsHeading(), inlineContent.getEgdsStandardLink(), null, egdsStylizedText);
    }

    @NotNull
    /* renamed from: c */
    public static final EgdsSpannableText m206038c(@NotNull EGDSSpannableText eGDSSpannableText) {
        Intrinsics.checkNotNullParameter(eGDSSpannableText, "<this>");
        return new EgdsSpannableText(C41063f.m123527n(), m206036a(eGDSSpannableText.m121584a()), eGDSSpannableText.getText());
    }
}
