package com.expedia.bookings.androidcommon.snackbar;

import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: SnackbarSubject.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000b\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/snackbar/SnackbarSubjectImpl;", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarSubject;", "Lxv3/o0;", "scope", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lxv3/o0;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "", GrowthMobileProviderImpl.MESSAGE, "", "onShowSnackbar", "(Ljava/lang/String;)V", "", "(I)V", "Lxv3/o0;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Law3/d0;", "_showSnackbar", "Law3/d0;", "Law3/i0;", "getShowSnackbar", "()Law3/i0;", "showSnackbar", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SnackbarSubjectImpl implements SnackbarSubject {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<String> _showSnackbar;

    @NotNull
    private final InterfaceC84103o0 scope;

    @NotNull
    private final StringSource stringSource;

    /* compiled from: SnackbarSubject.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.snackbar.SnackbarSubjectImpl$onShowSnackbar$1", m123675f = "SnackbarSubject.kt", m123676l = {22}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.androidcommon.snackbar.SnackbarSubjectImpl$onShowSnackbar$1 */
    public static final class C105531 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $message;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C105531(String str, Continuation<? super C105531> continuation) {
            super(2, continuation);
            this.$message = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SnackbarSubjectImpl.this.new C105531(this.$message, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = SnackbarSubjectImpl.this._showSnackbar;
                String str = this.$message;
                this.label = 1;
                if (interfaceC5595d0.emit(str, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C105531) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public SnackbarSubjectImpl(@NotNull InterfaceC84103o0 scope, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.scope = scope;
        this.stringSource = stringSource;
        this._showSnackbar = C5609k0.m25715b(0, 0, null, 7, null);
    }

    @Override // com.expedia.bookings.androidcommon.snackbar.SnackbarEventProducer
    @NotNull
    public InterfaceC5605i0<String> getShowSnackbar() {
        return this._showSnackbar;
    }

    @Override // com.expedia.bookings.androidcommon.snackbar.SnackbarObserver
    public void onShowSnackbar(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C84086k.m264625d(this.scope, null, null, new C105531(message, null), 3, null);
    }

    @Override // com.expedia.bookings.androidcommon.snackbar.SnackbarObserver
    public void onShowSnackbar(int message) {
        onShowSnackbar(this.stringSource.fetch(message));
    }
}
