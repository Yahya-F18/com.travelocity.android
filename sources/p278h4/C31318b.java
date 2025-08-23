package p278h4;

import aw3.InterfaceC5604i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p199e4.InterfaceC23924e;

/* compiled from: PreferenceDataStoreFactory.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005JF\u0010\r\u001a\u00020\u000221\u0010\f\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00108\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, m122960d2 = {"Lh4/b;", "Le4/e;", "Lh4/d;", "delegate", "<init>", "(Le4/e;)V", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "t", "Lkotlin/coroutines/Continuation;", "", "transform", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Le4/e;", "Law3/i;", "getData", "()Law3/i;", "data", "datastore-preferences-core"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: h4.b */
/* loaded from: classes.dex */
public final class C31318b implements InterfaceC23924e<AbstractC31320d> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC23924e<AbstractC31320d> delegate;

    /* compiled from: PreferenceDataStoreFactory.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lh4/d;", "it", "<anonymous>", "(Lh4/d;)Lh4/d;"}, m122961k = 3, m122962mv = {1, 5, 1})
    @DebugMetadata(m123674c = "androidx.datastore.preferences.core.PreferenceDataStore$updateData$2", m123675f = "PreferenceDataStoreFactory.kt", m123676l = {85}, m123677m = "invokeSuspend")
    /* renamed from: h4.b$a */
    public static final class a extends SuspendLambda implements Function2<AbstractC31320d, Continuation<? super AbstractC31320d>, Object> {

        /* renamed from: d */
        public int f117299d;

        /* renamed from: e */
        public /* synthetic */ Object f117300e;

        /* renamed from: f */
        public final /* synthetic */ Function2<AbstractC31320d, Continuation<? super AbstractC31320d>, Object> f117301f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super AbstractC31320d, ? super Continuation<? super AbstractC31320d>, ? extends Object> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f117301f = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.f117301f, continuation);
            aVar.f117300e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f117299d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AbstractC31320d abstractC31320d = (AbstractC31320d) this.f117300e;
                Function2<AbstractC31320d, Continuation<? super AbstractC31320d>, Object> function2 = this.f117301f;
                this.f117299d = 1;
                obj = function2.invoke(abstractC31320d, this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            AbstractC31320d abstractC31320d2 = (AbstractC31320d) obj;
            ((C31317a) abstractC31320d2).m93314g();
            return abstractC31320d2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull AbstractC31320d abstractC31320d, Continuation<? super AbstractC31320d> continuation) {
            return ((a) create(abstractC31320d, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C31318b(@NotNull InterfaceC23924e<AbstractC31320d> delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // p199e4.InterfaceC23924e
    /* renamed from: a */
    public Object mo70360a(@NotNull Function2<? super AbstractC31320d, ? super Continuation<? super AbstractC31320d>, ? extends Object> function2, @NotNull Continuation<? super AbstractC31320d> continuation) {
        return this.delegate.mo70360a(new a(function2, null), continuation);
    }

    @Override // p199e4.InterfaceC23924e
    @NotNull
    public InterfaceC5604i<AbstractC31320d> getData() {
        return this.delegate.getData();
    }
}
