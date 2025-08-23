package s72;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsGraphicText;
import ke.HttpURI;
import ke.Mark;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;

/* compiled from: EgdsGraphicTextExtension.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0001*\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\u0001*\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lge/c4;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lge/c4;)Z", "Llq/fi$a;", "b", "(Llq/fi$a;)Z", "Llq/fi$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Llq/fi$b;)Z", "Llq/fi$c;", "d", "(Llq/fi$c;)Z", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: s72.e */
/* loaded from: classes19.dex */
public final class C68029e {
    /* renamed from: a */
    public static final boolean m213500a(@NotNull EgdsGraphicText egdsGraphicText) {
        Intrinsics.checkNotNullParameter(egdsGraphicText, "<this>");
        UIGraphicFragment uIGraphicFragment = egdsGraphicText.getGraphic().getUIGraphicFragment();
        return (m213501b(uIGraphicFragment.getOnIcon()) && m213502c(uIGraphicFragment.getOnIllustration()) && m213503d(uIGraphicFragment.getOnMark())) ? false : true;
    }

    /* renamed from: b */
    public static final boolean m213501b(UIGraphicFragment.OnIcon onIcon) {
        return onIcon == null || onIcon.getIcon().getToken().length() == 0;
    }

    /* renamed from: c */
    public static final boolean m213502c(UIGraphicFragment.OnIllustration onIllustration) {
        return onIllustration == null || onIllustration.getLink().length() == 0;
    }

    /* renamed from: d */
    public static final boolean m213503d(UIGraphicFragment.OnMark onMark) {
        HttpURI httpURI;
        if (onMark == null) {
            return true;
        }
        Mark mark = onMark.getMark();
        if (mark.getToken().length() != 0) {
            return false;
        }
        Mark.Url url = mark.getUrl();
        String value = (url == null || (httpURI = url.getHttpURI()) == null) ? null : httpURI.getValue();
        return value == null || value.length() == 0;
    }
}
