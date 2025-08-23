package p628u1;

import android.os.CancellationSignal;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: ComposeScrollCaptureCallback.android.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aD\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012'\u0010\b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\u0002\b\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lxv3/o0;", "Landroid/os/CancellationSignal;", "signal", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "Lxv3/b2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lxv3/o0;Landroid/os/CancellationSignal;Lkotlin/jvm/functions/Function2;)Lxv3/b2;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: u1.e */
/* loaded from: classes.dex */
public final class C74634e {

    /* compiled from: ComposeScrollCaptureCallback.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "cause", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: u1.e$a */
    public static final class a extends Lambda implements Function1<Throwable, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CancellationSignal f301781d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CancellationSignal cancellationSignal) {
            super(1);
            this.f301781d = cancellationSignal;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
            invoke2(th4);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th4) {
            if (th4 != null) {
                this.f301781d.cancel();
            }
        }
    }

    /* renamed from: c */
    public static final InterfaceC84046b2 m234758c(InterfaceC84103o0 interfaceC84103o0, CancellationSignal cancellationSignal, Function2<? super InterfaceC84103o0, ? super Continuation<? super Unit>, ? extends Object> function2) {
        final InterfaceC84046b2 interfaceC84046b2M264625d = C84086k.m264625d(interfaceC84103o0, null, null, function2, 3, null);
        interfaceC84046b2M264625d.mo264438x(new a(cancellationSignal));
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: u1.d
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                C74634e.m234759d(interfaceC84046b2M264625d);
            }
        });
        return interfaceC84046b2M264625d;
    }

    /* renamed from: d */
    public static final void m234759d(InterfaceC84046b2 interfaceC84046b2) {
        InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
    }
}
