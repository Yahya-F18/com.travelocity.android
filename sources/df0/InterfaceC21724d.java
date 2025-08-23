package df0;

import cf0.DatadogContext;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ff0.InterfaceC27077b;
import gf0.InterfaceC29783a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: FeatureScope.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J3\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H'¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0001H&¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00028\u0000\"\b\b\u0000\u0010\u000f*\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Ldf0/d;", "", "", "forceNewBatch", "Lkotlin/Function2;", "Lcf0/a;", "Lff0/b;", "", "callback", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ZLkotlin/jvm/functions/Function2;)V", "event", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V", "Ldf0/a;", "T", "b", "()Ldf0/a;", "Lgf0/a;", "d", "()Lgf0/a;", "dataStore", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: df0.d */
/* loaded from: classes17.dex */
public interface InterfaceC21724d {

    /* compiled from: FeatureScope.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: df0.d$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m63809a(InterfaceC21724d interfaceC21724d, boolean z14, Function2 function2, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: withWriteContext");
            }
            if ((i14 & 1) != 0) {
                z14 = false;
            }
            interfaceC21724d.mo63807c(z14, function2);
        }
    }

    /* renamed from: a */
    void mo63805a(@NotNull Object event);

    @NotNull
    /* renamed from: b */
    <T extends InterfaceC21721a> T mo63806b();

    /* renamed from: c */
    void mo63807c(boolean forceNewBatch, @NotNull Function2<? super DatadogContext, ? super InterfaceC27077b, Unit> callback);

    @NotNull
    /* renamed from: d */
    InterfaceC29783a mo63808d();
}
