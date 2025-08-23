package t72;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import b82.AbstractC6229y0;
import b82.InterfaceC6183b0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.p063eg.shareduicomponents.identity.atos.ATOError;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.IdentityAccountTakeOverInput;
import org.jetbrains.annotations.NotNull;
import t72.AbstractC71858c;
import t72.C71864i;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ATOViewModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lt72/i;", "Landroidx/lifecycle/d1;", "Lt72/l;", "atoProcessor", "<init>", "(Lt72/l;)V", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "", "atoActions", "Landroid/content/Context;", "context", "Lb82/b0;", "intentProcessor", "", "p3", "(Ljava/lang/String;Ljava/util/List;Landroid/content/Context;Lb82/b0;)V", "d", "Lt72/l;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t72.i */
/* loaded from: classes19.dex */
public final class C71864i extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C71867l atoProcessor;

    /* compiled from: ATOViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.atos.ATOViewModel$processAto$1", m123675f = "ATOViewModel.kt", m123676l = {20}, m123677m = "invokeSuspend")
    /* renamed from: t72.i$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f288060d;

        /* renamed from: f */
        public final /* synthetic */ List<Object> f288062f;

        /* renamed from: g */
        public final /* synthetic */ Context f288063g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC6183b0 f288064h;

        /* renamed from: i */
        public final /* synthetic */ String f288065i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<? extends Object> list, Context context, InterfaceC6183b0 interfaceC6183b0, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f288062f = list;
            this.f288063g = context;
            this.f288064h = interfaceC6183b0;
            this.f288065i = str;
        }

        /* renamed from: w */
        public static final Unit m224266w(InterfaceC6183b0 interfaceC6183b0, Context context, String str, List list) {
            interfaceC6183b0.mo27344r1(context, new AbstractC6229y0.ATOIntent(str, new AbstractC71858c.ATOSuccessResult(list)));
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m224267x(InterfaceC6183b0 interfaceC6183b0, Context context, String str, List list) {
            interfaceC6183b0.mo27344r1(context, new AbstractC6229y0.ATOIntent(str, new AbstractC71858c.ATOErrorResult(list)));
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C71864i.this.new a(this.f288062f, this.f288063g, this.f288064h, this.f288065i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f288060d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C71867l c71867l = C71864i.this.atoProcessor;
                List<? extends Object> list = this.f288062f;
                final InterfaceC6183b0 interfaceC6183b0 = this.f288064h;
                final Context context = this.f288063g;
                final String str = this.f288065i;
                Function1<? super List<IdentityAccountTakeOverInput>, Unit> function1 = new Function1() { // from class: t72.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C71864i.a.m224266w(interfaceC6183b0, context, str, (List) obj2);
                    }
                };
                final InterfaceC6183b0 interfaceC6183b02 = this.f288064h;
                final Context context2 = this.f288063g;
                final String str2 = this.f288065i;
                Function1<? super List<? extends ATOError>, Unit> function12 = new Function1() { // from class: t72.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C71864i.a.m224267x(interfaceC6183b02, context2, str2, (List) obj2);
                    }
                };
                AppCompatActivity appCompatActivityM224286b = C71869n.m224286b(this.f288063g);
                this.f288060d = 1;
                if (c71867l.m224281h(list, function1, function12, appCompatActivityM224286b, this) == objM68194g) {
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
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C71864i(@NotNull C71867l atoProcessor) {
        Intrinsics.checkNotNullParameter(atoProcessor, "atoProcessor");
        this.atoProcessor = atoProcessor;
    }

    /* renamed from: p3 */
    public final void m224263p3(@NotNull String identifier, @NotNull List<? extends Object> atoActions, @NotNull Context context, @NotNull InterfaceC6183b0 intentProcessor) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(atoActions, "atoActions");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intentProcessor, "intentProcessor");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(atoActions, context, intentProcessor, identifier, null), 3, null);
    }
}
