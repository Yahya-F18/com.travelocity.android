package sr1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import rr1.AbstractC65899b;
import rr1.EmptyVO;

/* compiled from: GraphicResolver.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u0000 \u00052\u00020\u0001:\u0002\t\u0005J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00008&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lsr1/a;", "", "Llq/fi;", "graphic", "Lrr1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Llq/fi;Landroidx/compose/runtime/a;I)Lrr1/b;", "getNext", "()Lsr1/a;", "b", "(Lsr1/a;)V", "next", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sr1.a */
/* loaded from: classes18.dex */
public interface InterfaceC69616a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f279034a;

    /* compiled from: GraphicResolver.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u000e\u001a\u0004\u0018\u00010\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\t\u0010\rR3\u0010\u0014\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lsr1/a$a;", "Lsr1/a;", "<init>", "()V", "Llq/fi;", "graphic", "Lrr1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Llq/fi;Landroidx/compose/runtime/a;I)Lrr1/b;", "b", "Lsr1/a;", "d", "()Lsr1/a;", "(Lsr1/a;)V", "next", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkotlin/jvm/functions/Function3;", "graphicToVoBlock", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sr1.a$a */
    public static abstract class a implements InterfaceC69616a {

        /* renamed from: b, reason: from kotlin metadata */
        public InterfaceC69616a next;

        @Override // sr1.InterfaceC69616a
        @NotNull
        /* renamed from: a */
        public AbstractC65899b mo217410a(UIGraphicFragment uIGraphicFragment, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-2003845155);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2003845155, i14, -1, "com.eg.shareduicomponents.common.vo.graphic.resolvers.GraphicResolver.Base.resolve (GraphicResolver.kt:72)");
            }
            int i15 = i14 & 14;
            AbstractC65899b abstractC65899bInvoke = mo217412c().invoke(uIGraphicFragment, interfaceC3048a, Integer.valueOf(i15));
            if (abstractC65899bInvoke == null) {
                InterfaceC69616a next = getNext();
                abstractC65899bInvoke = next == null ? null : next.mo217410a(uIGraphicFragment, interfaceC3048a, i15);
            }
            if (abstractC65899bInvoke == null) {
                abstractC65899bInvoke = new EmptyVO(0, null, 3, null);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return abstractC65899bInvoke;
        }

        @Override // sr1.InterfaceC69616a
        /* renamed from: b */
        public void mo217411b(InterfaceC69616a interfaceC69616a) {
            this.next = interfaceC69616a;
        }

        @NotNull
        /* renamed from: c */
        public abstract Function3<UIGraphicFragment, InterfaceC3048a, Integer, AbstractC65899b> mo217412c();

        /* renamed from: d, reason: from getter */
        public InterfaceC69616a getNext() {
            return this.next;
        }
    }

    /* compiled from: GraphicResolver.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0006\"\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lsr1/a$b;", "", "<init>", "()V", "Lsr1/a;", "first", "", "resolver", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsr1/a;[Lsr1/a;)Lsr1/a;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sr1.a$b, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f279034a = new Companion();

        @NotNull
        /* renamed from: a */
        public final InterfaceC69616a m217414a(@NotNull InterfaceC69616a first, @NotNull InterfaceC69616a... resolver) {
            Intrinsics.checkNotNullParameter(first, "first");
            Intrinsics.checkNotNullParameter(resolver, "resolver");
            int length = resolver.length;
            int i14 = 0;
            InterfaceC69616a interfaceC69616a = first;
            while (i14 < length) {
                InterfaceC69616a interfaceC69616a2 = resolver[i14];
                interfaceC69616a.mo217411b(interfaceC69616a2);
                i14++;
                interfaceC69616a = interfaceC69616a2;
            }
            return first;
        }
    }

    @NotNull
    /* renamed from: a */
    AbstractC65899b mo217410a(UIGraphicFragment uIGraphicFragment, InterfaceC3048a interfaceC3048a, int i14);

    /* renamed from: b */
    void mo217411b(InterfaceC69616a interfaceC69616a);
}
