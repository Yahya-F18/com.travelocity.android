package h33;

import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import x23.BadgeInfo;
import x23.C81487d;

/* compiled from: EGFlightCardViewModel.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0016\u0010\r\u001a\u0004\u0018\u00010\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\bR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\bR\u0014\u0010\u0011\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\bR\u0014\u0010\u0013\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\bR\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\bR\u0014\u0010\u0019\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\bR\u0014\u0010\u001f\u001a\u00020\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u0004\u0018\u00010 8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0016\u0010%\u001a\u0004\u0018\u00010\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\bR\u0014\u0010'\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\b¨\u0006("}, m122960d2 = {"Lh33/c;", "Landroid/view/View$OnClickListener;", "", "getId", "()I", "id", "", "H", "()Ljava/lang/String;", "featureHeaderText", "i", "time", "L", "differentialDayArrival", "K", "urgencyMessaging", "i0", "locations", "d0", "durationAndStops", "m0", "layoverInfo", "Lcom/expedia/bookings/data/DrawableResource;", "M", "()Lcom/expedia/bookings/data/DrawableResource;", "airlineLogo", "P", "airlineName", "Lx23/d;", "k", "()Lx23/d;", "priceInfo", "Lx23/a;", "E", "()Lx23/a;", "badge", "I", "covidHygieneMessage", "getContentDescription", "contentDescription", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h33.c */
/* loaded from: classes3.dex */
public interface InterfaceViewOnClickListenerC31316c extends View.OnClickListener {
    /* renamed from: E */
    BadgeInfo m93298E();

    /* renamed from: H */
    String m93299H();

    /* renamed from: I */
    String m93300I();

    /* renamed from: K */
    String m93301K();

    /* renamed from: L */
    String m93302L();

    @NotNull
    /* renamed from: M */
    DrawableResource m93303M();

    @NotNull
    /* renamed from: P */
    String m93304P();

    @NotNull
    /* renamed from: d0 */
    String m93305d0();

    @NotNull
    String getContentDescription();

    int getId();

    @NotNull
    /* renamed from: i */
    String m93306i();

    @NotNull
    /* renamed from: i0 */
    String m93307i0();

    @NotNull
    /* renamed from: k */
    C81487d m93308k();

    /* renamed from: m0 */
    String m93309m0();
}
