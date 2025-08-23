package cw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionalElement;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConcurrentLinkedList.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ai\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u000226\u0010\b\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00028\u00000\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a#\u0010\u000e\u001a\u00028\u0000\"\u000e\b\u0000\u0010\r*\b\u0012\u0004\u0012\u00028\u00000\f*\u00028\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a?\u0010\u0017\u001a\u00020\u0015*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0082\b¢\u0006\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lcw3/z;", "S", "", "id", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "prev", "createNewSegment", "Lcw3/a0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcw3/z;JLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "Lcw3/b;", "N", "b", "(Lcw3/b;)Lcw3/b;", "", "", "delta", "Lkotlin/Function1;", "cur", "", ConditionalElement.JSON_PROPERTY_CONDITION, "addConditionally", "(Ljava/lang/Object;ILkotlin/jvm/functions/Function1;)Z", "Lcw3/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcw3/c0;", "CLOSED", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cw3.a */
/* loaded from: classes11.dex */
public final class C20870a {

    /* renamed from: a */
    @NotNull
    public static final C20875c0 f71938a = new C20875c0("CLOSED");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [cw3.b] */
    @NotNull
    /* renamed from: b */
    public static final <N extends AbstractC20872b<N>> N m61024b(@NotNull N n14) {
        while (true) {
            Object objM61036g = n14.m61036g();
            if (objM61036g == f71938a) {
                return n14;
            }
            ?? r04 = (AbstractC20872b) objM61036g;
            if (r04 != 0) {
                n14 = r04;
            } else if (n14.m61040m()) {
                return n14;
            }
        }
    }

    @NotNull
    /* renamed from: c */
    public static final <S extends AbstractC20909z<S>> Object m61025c(@NotNull S s14, long j14, @NotNull Function2<? super Long, ? super S, ? extends S> function2) {
        while (true) {
            if (s14.id >= j14 && !s14.mo61038k()) {
                return C20871a0.m61026a(s14);
            }
            Object objM61036g = s14.m61036g();
            if (objM61036g == f71938a) {
                return C20871a0.m61026a(f71938a);
            }
            S sInvoke = (S) ((AbstractC20872b) objM61036g);
            if (sInvoke == null) {
                sInvoke = function2.invoke(Long.valueOf(s14.id + 1), s14);
                if (s14.m61042o(sInvoke)) {
                    if (s14.mo61038k()) {
                        s14.m61041n();
                    }
                }
            }
            s14 = sInvoke;
        }
    }
}
