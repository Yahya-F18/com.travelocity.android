package p761y1;

import android.os.Build;
import android.text.StaticLayout;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: StaticLayoutFactory.android.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ly1/i0;", "Ly1/t0;", "<init>", "()V", "Ly1/u0;", Navigation.CAR_SEARCH_PARAMS, "Landroid/text/StaticLayout;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly1/u0;)Landroid/text/StaticLayout;", "layout", "", "useFallbackLineSpacing", "b", "(Landroid/text/StaticLayout;Z)Z", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y1.i0 */
/* loaded from: classes.dex */
public final class C84552i0 implements InterfaceC84574t0 {
    @Override // p761y1.InterfaceC84574t0
    @NotNull
    /* renamed from: a */
    public StaticLayout mo266101a(@NotNull C84576u0 params) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(params.getText(), params.getStart(), params.getEnd(), params.getPaint(), params.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
        builderObtain.setTextDirection(params.getTextDir());
        builderObtain.setAlignment(params.getAlignment());
        builderObtain.setMaxLines(params.getMaxLines());
        builderObtain.setEllipsize(params.getEllipsize());
        builderObtain.setEllipsizedWidth(params.getEllipsizedWidth());
        builderObtain.setLineSpacing(params.getLineSpacingExtra(), params.getLineSpacingMultiplier());
        builderObtain.setIncludePad(params.getIncludePadding());
        builderObtain.setBreakStrategy(params.getBreakStrategy());
        builderObtain.setHyphenationFrequency(params.getHyphenationFrequency());
        builderObtain.setIndents(params.getLeftIndents(), params.getRightIndents());
        int i14 = Build.VERSION.SDK_INT;
        C84554j0.m266106a(builderObtain, params.getJustificationMode());
        C84556k0.m266110a(builderObtain, params.getUseFallbackLineSpacing());
        if (i14 >= 33) {
            C84570r0.m266139b(builderObtain, params.getLineBreakStyle(), params.getLineBreakWordStyle());
        }
        return builderObtain.build();
    }

    @Override // p761y1.InterfaceC84574t0
    /* renamed from: b */
    public boolean mo266102b(@NotNull StaticLayout layout, boolean useFallbackLineSpacing) {
        return Build.VERSION.SDK_INT >= 33 ? C84570r0.m266138a(layout) : useFallbackLineSpacing;
    }
}
