package g82;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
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
import t72.C71867l;
import t72.C71869n;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: AtoProcessorViewModel.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005Jw\u0010\u0015\u001a\u00020\u00102\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2'\u0010\u0011\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\f0\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000b2)\b\u0002\u0010\u0014\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00120\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lg82/b;", "Landroidx/lifecycle/d1;", "Lt72/l;", "atoProcessor", "<init>", "(Lt72/l;)V", "", "", "atoActions", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "Lmd0/yh1;", "Lkotlin/ParameterName;", "name", "atos", "", "onSuccess", "Lcom/eg/shareduicomponents/identity/atos/ATOError;", "errors", "onFailure", "q3", "(Ljava/util/List;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "d", "Lt72/l;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g82.b */
/* loaded from: classes19.dex */
public abstract class AbstractC29130b extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C71867l atoProcessor;

    /* compiled from: AtoProcessorViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.common.AtoProcessorViewModel$processAto$2", m123675f = "AtoProcessorViewModel.kt", m123676l = {22}, m123677m = "invokeSuspend")
    /* renamed from: g82.b$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f108126d;

        /* renamed from: f */
        public final /* synthetic */ List<Object> f108128f;

        /* renamed from: g */
        public final /* synthetic */ Function1<List<IdentityAccountTakeOverInput>, Unit> f108129g;

        /* renamed from: h */
        public final /* synthetic */ Function1<List<? extends ATOError>, Unit> f108130h;

        /* renamed from: i */
        public final /* synthetic */ Context f108131i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends Object> list, Function1<? super List<IdentityAccountTakeOverInput>, Unit> function1, Function1<? super List<? extends ATOError>, Unit> function12, Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f108128f = list;
            this.f108129g = function1;
            this.f108130h = function12;
            this.f108131i = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC29130b.this.new a(this.f108128f, this.f108129g, this.f108130h, this.f108131i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f108126d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C71867l c71867l = AbstractC29130b.this.atoProcessor;
                List<? extends Object> list = this.f108128f;
                Function1<List<IdentityAccountTakeOverInput>, Unit> function1 = this.f108129g;
                Function1<List<? extends ATOError>, Unit> function12 = this.f108130h;
                AppCompatActivity appCompatActivityM224286b = C71869n.m224286b(this.f108131i);
                this.f108126d = 1;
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

    public AbstractC29130b(@NotNull C71867l atoProcessor) {
        Intrinsics.checkNotNullParameter(atoProcessor, "atoProcessor");
        this.atoProcessor = atoProcessor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r3 */
    public static /* synthetic */ void m86703r3(AbstractC29130b abstractC29130b, List list, Context context, Function1 function1, Function1 function12, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: processAto");
        }
        if ((i14 & 8) != 0) {
            function12 = new Function1() { // from class: g82.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return AbstractC29130b.m86704s3((List) obj2);
                }
            };
        }
        abstractC29130b.m86705q3(list, context, function1, function12);
    }

    /* renamed from: s3 */
    public static final Unit m86704s3(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: q3 */
    public final void m86705q3(@NotNull List<? extends Object> atoActions, @NotNull Context context, @NotNull Function1<? super List<IdentityAccountTakeOverInput>, Unit> onSuccess, @NotNull Function1<? super List<? extends ATOError>, Unit> onFailure) {
        Intrinsics.checkNotNullParameter(atoActions, "atoActions");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(atoActions, onSuccess, onFailure, context, null), 3, null);
    }
}
