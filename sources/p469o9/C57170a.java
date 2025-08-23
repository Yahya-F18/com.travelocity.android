package p469o9;

import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4149x;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84046b2;

/* compiled from: RequestDelegate.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lo9/a;", "Lo9/o;", "Landroidx/lifecycle/q;", "lifecycle", "Lxv3/b2;", "job", "<init>", "(Landroidx/lifecycle/q;Lxv3/b2;)V", "", "start", "()V", "m", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/lifecycle/x;", "owner", "onDestroy", "(Landroidx/lifecycle/x;)V", "d", "Landroidx/lifecycle/q;", "e", "Lxv3/b2;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: o9.a */
/* loaded from: classes12.dex */
public final class C57170a implements InterfaceC57184o {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4126q lifecycle;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84046b2 job;

    public C57170a(@NotNull AbstractC4126q abstractC4126q, @NotNull InterfaceC84046b2 interfaceC84046b2) {
        this.lifecycle = abstractC4126q;
        this.job = interfaceC84046b2;
    }

    /* renamed from: a */
    public void m178165a() {
        InterfaceC84046b2.a.m264439a(this.job, null, 1, null);
    }

    @Override // p469o9.InterfaceC57184o
    /* renamed from: m */
    public void mo178166m() {
        this.lifecycle.mo18746d(this);
    }

    @Override // androidx.view.InterfaceC4096h
    public void onDestroy(@NotNull InterfaceC4149x owner) {
        m178165a();
    }

    @Override // p469o9.InterfaceC57184o
    public void start() {
        this.lifecycle.mo18743a(this);
    }
}
