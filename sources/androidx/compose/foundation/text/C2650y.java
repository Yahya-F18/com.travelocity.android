package androidx.compose.foundation.text;

import androidx.collection.C1764l0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C53473n2;
import kotlin.InterfaceC53434f1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.C0007c;
import p002a0.C0008d;
import p002a0.C0010f;
import p002a0.C0011g;
import p002a0.InterfaceC0013i;
import p002a0.InterfaceC0014j;
import p002a0.InterfaceC0018n;

/* compiled from: LinkStateInteractionSourceObserver.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0018\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u001c\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/foundation/text/y;", "", "<init>", "()V", "La0/j;", "interactionSource", "", "e", "(La0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "Focused", "b", "Hovered", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Pressed", "Ln0/f1;", "d", "Ln0/f1;", "interactionState", "", PhoneLaunchActivity.TAG, "()Z", "isFocused", "g", "isHovered", "h", "isPressed", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.y */
/* loaded from: classes.dex */
public final class C2650y {

    /* renamed from: a, reason: from kotlin metadata */
    public final int Focused = 1;

    /* renamed from: b, reason: from kotlin metadata */
    public final int Hovered = 2;

    /* renamed from: c, reason: from kotlin metadata */
    public final int Pressed = 4;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53434f1 interactionState = C53473n2.m167575a(0);

    /* compiled from: LinkStateInteractionSourceObserver.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"La0/i;", "interaction", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La0/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.y$a */
    public static final class a<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ C1764l0<InterfaceC0013i> f13728d;

        /* renamed from: e */
        public final /* synthetic */ C2650y f13729e;

        public a(C1764l0<InterfaceC0013i> c1764l0, C2650y c2650y) {
            this.f13728d = c1764l0;
            this.f13729e = c2650y;
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(@NotNull InterfaceC0013i interfaceC0013i, @NotNull Continuation<? super Unit> continuation) {
            int i14;
            if (interfaceC0013i instanceof C0010f ? true : interfaceC0013i instanceof C0007c ? true : interfaceC0013i instanceof InterfaceC0018n.b) {
                this.f13728d.m6144e(interfaceC0013i);
            } else if (interfaceC0013i instanceof C0011g) {
                this.f13728d.m6147h(((C0011g) interfaceC0013i).getEnter());
            } else if (interfaceC0013i instanceof C0008d) {
                this.f13728d.m6147h(((C0008d) interfaceC0013i).getFocus());
            } else if (interfaceC0013i instanceof InterfaceC0018n.c) {
                this.f13728d.m6147h(((InterfaceC0018n.c) interfaceC0013i).getPress());
            } else if (interfaceC0013i instanceof InterfaceC0018n.a) {
                this.f13728d.m6147h(((InterfaceC0018n.a) interfaceC0013i).getPress());
            }
            C1764l0<InterfaceC0013i> c1764l0 = this.f13728d;
            C2650y c2650y = this.f13729e;
            Object[] objArr = c1764l0.content;
            int i15 = c1764l0._size;
            int i16 = 0;
            for (int i17 = 0; i17 < i15; i17++) {
                InterfaceC0013i interfaceC0013i2 = (InterfaceC0013i) objArr[i17];
                if (interfaceC0013i2 instanceof C0010f) {
                    i14 = c2650y.Hovered;
                } else if (interfaceC0013i2 instanceof C0007c) {
                    i14 = c2650y.Focused;
                } else if (interfaceC0013i2 instanceof InterfaceC0018n.b) {
                    i14 = c2650y.Pressed;
                }
                i16 |= i14;
            }
            this.f13729e.interactionState.setIntValue(i16);
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public final Object m10462e(@NotNull InterfaceC0014j interfaceC0014j, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect = interfaceC0014j.mo15c().collect(new a(new C1764l0(0, 1, null), this), continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    /* renamed from: f */
    public final boolean m10463f() {
        return (this.Focused & this.interactionState.getIntValue()) != 0;
    }

    /* renamed from: g */
    public final boolean m10464g() {
        return (this.Hovered & this.interactionState.getIntValue()) != 0;
    }

    /* renamed from: h */
    public final boolean m10465h() {
        return (this.Pressed & this.interactionState.getIntValue()) != 0;
    }
}
