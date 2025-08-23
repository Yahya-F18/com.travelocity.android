package com.p063eg.shareduicomponents.destination.besttimetogo;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationBestTimeToGoVM.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR+\u0010\u0012\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00048F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\bR+\u0010\u0016\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/eg/shareduicomponents/destination/besttimetogo/j1;", "", "<init>", "()V", "", "monthSelected", "", "e", "(I)V", "", "newValue", PhoneLaunchActivity.TAG, "(Z)V", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/i1;", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "monthGraphSelectedIndex", "b", "()Z", "d", "shouldShowLegalSheet", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.destination.besttimetogo.j1 */
/* loaded from: classes18.dex */
public final class C9180j1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 monthGraphSelectedIndex = C53513x2.m167685f(0, null, 2, null);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 shouldShowLegalSheet = C53513x2.m167685f(Boolean.FALSE, null, 2, null);

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final int m36153a() {
        return ((Number) this.monthGraphSelectedIndex.getValue()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final boolean m36154b() {
        return ((Boolean) this.shouldShowLegalSheet.getValue()).booleanValue();
    }

    /* renamed from: c */
    public final void m36155c(int i14) {
        this.monthGraphSelectedIndex.setValue(Integer.valueOf(i14));
    }

    /* renamed from: d */
    public final void m36156d(boolean z14) {
        this.shouldShowLegalSheet.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: e */
    public final void m36157e(int monthSelected) {
        m36155c(monthSelected);
    }

    /* renamed from: f */
    public final void m36158f(boolean newValue) {
        m36156d(newValue);
    }
}
