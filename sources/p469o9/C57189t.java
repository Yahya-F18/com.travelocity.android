package p469o9;

import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4147w;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p265g9.InterfaceC29139e;
import p532q9.InterfaceC62111b;
import p615t9.C71911i;
import p615t9.C71915m;
import xv3.InterfaceC84046b2;

/* compiled from: RequestDelegate.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lo9/t;", "Lo9/o;", "Lg9/e;", "imageLoader", "Lo9/i;", "initialRequest", "Lq9/b;", "target", "Landroidx/lifecycle/q;", "lifecycle", "Lxv3/b2;", "job", "<init>", "(Lg9/e;Lo9/i;Lq9/b;Landroidx/lifecycle/q;Lxv3/b2;)V", "", "b", "()V", "l0", "start", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/lifecycle/x;", "owner", "onDestroy", "(Landroidx/lifecycle/x;)V", "d", "Lg9/e;", "e", "Lo9/i;", PhoneLaunchActivity.TAG, "Lq9/b;", "g", "Landroidx/lifecycle/q;", "h", "Lxv3/b2;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: o9.t */
/* loaded from: classes12.dex */
public final class C57189t implements InterfaceC57184o {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC29139e imageLoader;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C57178i initialRequest;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC62111b<?> target;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4126q lifecycle;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84046b2 job;

    public C57189t(@NotNull InterfaceC29139e interfaceC29139e, @NotNull C57178i c57178i, @NotNull InterfaceC62111b<?> interfaceC62111b, @NotNull AbstractC4126q abstractC4126q, @NotNull InterfaceC84046b2 interfaceC84046b2) {
        this.imageLoader = interfaceC29139e;
        this.initialRequest = c57178i;
        this.target = interfaceC62111b;
        this.lifecycle = abstractC4126q;
        this.job = interfaceC84046b2;
    }

    /* renamed from: a */
    public void m178313a() {
        InterfaceC84046b2.a.m264439a(this.job, null, 1, null);
        InterfaceC62111b<?> interfaceC62111b = this.target;
        if (interfaceC62111b instanceof InterfaceC4147w) {
            this.lifecycle.mo18746d((InterfaceC4147w) interfaceC62111b);
        }
        this.lifecycle.mo18746d(this);
    }

    /* renamed from: b */
    public final void m178314b() {
        this.imageLoader.mo86755b(this.initialRequest);
    }

    @Override // p469o9.InterfaceC57184o
    /* renamed from: l0 */
    public void mo178301l0() {
        if (this.target.getView().isAttachedToWindow()) {
            return;
        }
        C71915m.m224470l(this.target.getView()).m178317c(this);
        throw new CancellationException("'ViewTarget.view' must be attached to a window.");
    }

    @Override // androidx.view.InterfaceC4096h
    public void onDestroy(@NotNull InterfaceC4149x owner) {
        C71915m.m224470l(this.target.getView()).m178315a();
    }

    @Override // p469o9.InterfaceC57184o
    public void start() {
        this.lifecycle.mo18743a(this);
        InterfaceC62111b<?> interfaceC62111b = this.target;
        if (interfaceC62111b instanceof InterfaceC4147w) {
            C71911i.m224450b(this.lifecycle, (InterfaceC4147w) interfaceC62111b);
        }
        C71915m.m224470l(this.target.getView()).m178317c(this);
    }
}
