package androidx.compose.runtime;

import androidx.collection.C1762k0;
import androidx.collection.C1768n0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.C53417c;
import kotlin.C53493s2;
import kotlin.EnumC53475o0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53462l;
import kotlin.InterfaceC53489r2;
import kotlin.InterfaceC53508w1;
import kotlin.InterfaceC53516y1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecomposeScopeImpl.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\"\b\u0000\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0001\u001eB\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\f\u001a\u00020\u000b*\u0006\u0012\u0002\b\u00030\u00072\u0018\u0010\n\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0019\u0010\u0006J\u000f\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J)\u0010\u001e\u001a\u00020\u00102\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00100\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001c¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0010¢\u0006\u0004\b#\u0010\u0018J\u0015\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\t¢\u0006\u0004\b%\u0010&J#\u0010'\u001a\u00020\u00102\n\u0010$\u001a\u0006\u0012\u0002\b\u00030\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b*\u0010&J\r\u0010+\u001a\u00020\u0010¢\u0006\u0004\b+\u0010\u0018J#\u0010.\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u0010\u0018\u00010,2\u0006\u0010 \u001a\u00020\u001c¢\u0006\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010!R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R$\u0010:\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R*\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010=\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010!R\u001e\u0010@\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010?R*\u0010B\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010AR$\u0010G\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010J\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8@@BX\u0080\u000e¢\u0006\f\u001a\u0004\bH\u0010D\"\u0004\bI\u0010FR\u0011\u0010L\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bK\u0010DR\u0011\u0010N\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bM\u0010DR$\u0010Q\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bO\u0010D\"\u0004\bP\u0010FR$\u0010T\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bR\u0010D\"\u0004\bS\u0010FR$\u0010W\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bU\u0010D\"\u0004\bV\u0010FR$\u0010Z\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bX\u0010D\"\u0004\bY\u0010FR$\u0010]\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b[\u0010D\"\u0004\b\\\u0010FR\u0011\u0010_\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b^\u0010D¨\u0006`"}, m122960d2 = {"Landroidx/compose/runtime/g;", "Ln0/i2;", "Ln0/w1;", "Ln0/y1;", "owner", "<init>", "(Ln0/y1;)V", "Landroidx/compose/runtime/e;", "Landroidx/collection/n0;", "", "dependencies", "", PhoneLaunchActivity.TAG, "(Landroidx/compose/runtime/e;Landroidx/collection/n0;)Z", "Landroidx/compose/runtime/a;", "composer", "", "g", "(Landroidx/compose/runtime/a;)V", "value", "Ln0/o0;", "s", "(Ljava/lang/Object;)Ln0/o0;", "x", "()V", "e", "invalidate", "Lkotlin/Function2;", "", "block", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function2;)V", "token", "I", "(I)V", "z", "instance", "w", "(Ljava/lang/Object;)Z", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/runtime/e;Ljava/lang/Object;)V", "instances", "u", "y", "Lkotlin/Function1;", "Ln0/l;", "h", "(I)Lkotlin/jvm/functions/Function1;", "flags", "b", "Ln0/y1;", "Ln0/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln0/c;", "i", "()Ln0/c;", "A", "(Ln0/c;)V", "anchor", "d", "Lkotlin/jvm/functions/Function2;", "currentToken", "Landroidx/collection/k0;", "Landroidx/collection/k0;", "trackedInstances", "Landroidx/collection/n0;", "trackedDependencies", "o", "()Z", "F", "(Z)V", "rereading", "p", "G", "skipped", "r", "valid", "j", "canRecompose", "q", "H", "used", "k", "B", "defaultsInScope", "l", "C", "defaultsInvalid", "n", "E", "requiresRecompose", "m", "D", "forcedRecompose", "t", "isConditional", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.runtime.g */
/* loaded from: classes.dex */
public final class C3054g implements InterfaceC53450i2, InterfaceC53508w1 {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    public static final int f17773i = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public int flags;

    /* renamed from: b, reason: from kotlin metadata */
    public InterfaceC53516y1 owner;

    /* renamed from: c, reason: from kotlin metadata */
    public C53417c anchor;

    /* renamed from: d, reason: from kotlin metadata */
    public Function2<? super InterfaceC3048a, ? super Integer, Unit> block;

    /* renamed from: e, reason: from kotlin metadata */
    public int currentToken;

    /* renamed from: f, reason: from kotlin metadata */
    public C1762k0<Object> trackedInstances;

    /* renamed from: g, reason: from kotlin metadata */
    public C1768n0<InterfaceC3052e<?>, Object> trackedDependencies;

    /* compiled from: RecomposeScopeImpl.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/runtime/g$a;", "", "<init>", "()V", "Landroidx/compose/runtime/j;", "slots", "", "Ln0/c;", "anchors", "Ln0/y1;", "newOwner", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/j;Ljava/util/List;Ln0/y1;)V", "Landroidx/compose/runtime/i;", "", "b", "(Landroidx/compose/runtime/i;Ljava/util/List;)Z", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.runtime.g$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m12558a(@NotNull SlotWriter slots, @NotNull List<C53417c> anchors, @NotNull InterfaceC53516y1 newOwner) {
            if (anchors.isEmpty()) {
                return;
            }
            int size = anchors.size();
            for (int i14 = 0; i14 < size; i14++) {
                Object objM12715b1 = slots.m12715b1(anchors.get(i14), 0);
                C3054g c3054g = objM12715b1 instanceof C3054g ? (C3054g) objM12715b1 : null;
                if (c3054g != null) {
                    c3054g.m12536e(newOwner);
                }
            }
        }

        /* renamed from: b */
        public final boolean m12559b(@NotNull C3056i slots, @NotNull List<C53417c> anchors) {
            if (!anchors.isEmpty()) {
                int size = anchors.size();
                for (int i14 = 0; i14 < size; i14++) {
                    C53417c c53417c = anchors.get(i14);
                    if (slots.m12615G(c53417c) && (slots.m12617J(slots.m12621j(c53417c), 0) instanceof C3054g)) {
                        return true;
                    }
                }
            }
            return false;
        }

        public Companion() {
        }
    }

    /* compiled from: RecomposeScopeImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ln0/l;", "composition", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/l;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.runtime.g$b */
    public static final class b extends Lambda implements Function1<InterfaceC53462l, Unit> {

        /* renamed from: e */
        public final /* synthetic */ int f17782e;

        /* renamed from: f */
        public final /* synthetic */ C1762k0<Object> f17783f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14, C1762k0<Object> c1762k0) {
            super(1);
            this.f17782e = i14;
            this.f17783f = c1762k0;
        }

        /* renamed from: a */
        public final void m12560a(@NotNull InterfaceC53462l interfaceC53462l) {
            int i14;
            if (C3054g.this.currentToken != this.f17782e || !Intrinsics.m123810e(this.f17783f, C3054g.this.trackedInstances) || !(interfaceC53462l instanceof CompositionImpl)) {
                return;
            }
            C1762k0<Object> c1762k0 = this.f17783f;
            int i15 = this.f17782e;
            C3054g c3054g = C3054g.this;
            long[] jArr = c1762k0.metadata;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i16 = 0;
            while (true) {
                long j14 = jArr[i16];
                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i17 = 8;
                    int i18 = 8 - ((~(i16 - length)) >>> 31);
                    int i19 = 0;
                    while (i19 < i18) {
                        if ((255 & j14) < 128) {
                            int i24 = (i16 << 3) + i19;
                            Object obj = c1762k0.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String[i24];
                            boolean z14 = c1762k0.values[i24] != i15;
                            if (z14) {
                                CompositionImpl compositionImpl = (CompositionImpl) interfaceC53462l;
                                compositionImpl.m12327J(obj, c3054g);
                                i14 = i17;
                                if (obj instanceof InterfaceC3052e) {
                                    compositionImpl.m12326I((InterfaceC3052e) obj);
                                    C1768n0 c1768n0 = c3054g.trackedDependencies;
                                    if (c1768n0 != null) {
                                        c1768n0.m6174p(obj);
                                    }
                                }
                            } else {
                                i14 = i17;
                            }
                            if (z14) {
                                c1762k0.m6132q(i24);
                            }
                        } else {
                            i14 = i17;
                        }
                        j14 >>= i14;
                        i19++;
                        i17 = i14;
                    }
                    if (i18 != i17) {
                        return;
                    }
                }
                if (i16 == length) {
                    return;
                } else {
                    i16++;
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC53462l interfaceC53462l) {
            m12560a(interfaceC53462l);
            return Unit.f159932a;
        }
    }

    public C3054g(InterfaceC53516y1 interfaceC53516y1) {
        this.owner = interfaceC53516y1;
    }

    /* renamed from: A */
    public final void m12526A(C53417c c53417c) {
        this.anchor = c53417c;
    }

    /* renamed from: B */
    public final void m12527B(boolean z14) {
        if (z14) {
            this.flags |= 2;
        } else {
            this.flags &= -3;
        }
    }

    /* renamed from: C */
    public final void m12528C(boolean z14) {
        if (z14) {
            this.flags |= 4;
        } else {
            this.flags &= -5;
        }
    }

    /* renamed from: D */
    public final void m12529D(boolean z14) {
        if (z14) {
            this.flags |= 64;
        } else {
            this.flags &= -65;
        }
    }

    /* renamed from: E */
    public final void m12530E(boolean z14) {
        if (z14) {
            this.flags |= 8;
        } else {
            this.flags &= -9;
        }
    }

    /* renamed from: F */
    public final void m12531F(boolean z14) {
        if (z14) {
            this.flags |= 32;
        } else {
            this.flags &= -33;
        }
    }

    /* renamed from: G */
    public final void m12532G(boolean z14) {
        if (z14) {
            this.flags |= 16;
        } else {
            this.flags &= -17;
        }
    }

    /* renamed from: H */
    public final void m12533H(boolean z14) {
        if (z14) {
            this.flags |= 1;
        } else {
            this.flags &= -2;
        }
    }

    /* renamed from: I */
    public final void m12534I(int token) {
        this.currentToken = token;
        m12532G(false);
    }

    @Override // kotlin.InterfaceC53450i2
    /* renamed from: a */
    public void mo12535a(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> block) {
        this.block = block;
    }

    /* renamed from: e */
    public final void m12536e(@NotNull InterfaceC53516y1 owner) {
        this.owner = owner;
    }

    /* renamed from: f */
    public final boolean m12537f(InterfaceC3052e<?> interfaceC3052e, C1768n0<InterfaceC3052e<?>, Object> c1768n0) {
        Intrinsics.m123813h(interfaceC3052e, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        InterfaceC53489r2<?> policy = interfaceC3052e.getPolicy();
        if (policy == null) {
            policy = C53493s2.m167633t();
        }
        return !policy.mo9509a(interfaceC3052e.mo12502z().mo12504a(), c1768n0.m6268c(interfaceC3052e));
    }

    /* renamed from: g */
    public final void m12538g(@NotNull InterfaceC3048a composer) {
        Unit unit;
        Function2<? super InterfaceC3048a, ? super Integer, Unit> function2 = this.block;
        if (function2 != null) {
            function2.invoke(composer, 1);
            unit = Unit.f159932a;
        } else {
            unit = null;
        }
        if (unit == null) {
            throw new IllegalStateException("Invalid restart scope");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.jvm.functions.Function1<kotlin.InterfaceC53462l, kotlin.Unit> m12539h(int r20) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            androidx.collection.k0<java.lang.Object> r2 = r0.trackedInstances
            r3 = 0
            if (r2 == 0) goto L5b
            boolean r4 = r0.m12547p()
            if (r4 != 0) goto L5b
            java.lang.Object[] r4 = r2.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String
            int[] r5 = r2.values
            long[] r6 = r2.metadata
            int r7 = r6.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L5b
            r8 = 0
            r9 = r8
        L1c:
            r10 = r6[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L56
            int r12 = r9 - r7
            int r12 = ~r12
            int r12 = r12 >>> 31
            r13 = 8
            int r12 = 8 - r12
            r14 = r8
        L36:
            if (r14 >= r12) goto L54
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r10
            r17 = 128(0x80, double:6.32E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L50
            int r15 = r9 << 3
            int r15 = r15 + r14
            r16 = r4[r15]
            r15 = r5[r15]
            if (r15 == r1) goto L50
            androidx.compose.runtime.g$b r3 = new androidx.compose.runtime.g$b
            r3.<init>(r1, r2)
            return r3
        L50:
            long r10 = r10 >> r13
            int r14 = r14 + 1
            goto L36
        L54:
            if (r12 != r13) goto L5b
        L56:
            if (r9 == r7) goto L5b
            int r9 = r9 + 1
            goto L1c
        L5b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.C3054g.m12539h(int):kotlin.jvm.functions.Function1");
    }

    /* renamed from: i, reason: from getter */
    public final C53417c getAnchor() {
        return this.anchor;
    }

    @Override // kotlin.InterfaceC53508w1
    public void invalidate() {
        InterfaceC53516y1 interfaceC53516y1 = this.owner;
        if (interfaceC53516y1 != null) {
            interfaceC53516y1.mo12342m(this, null);
        }
    }

    /* renamed from: j */
    public final boolean m12541j() {
        return this.block != null;
    }

    /* renamed from: k */
    public final boolean m12542k() {
        return (this.flags & 2) != 0;
    }

    /* renamed from: l */
    public final boolean m12543l() {
        return (this.flags & 4) != 0;
    }

    /* renamed from: m */
    public final boolean m12544m() {
        return (this.flags & 64) != 0;
    }

    /* renamed from: n */
    public final boolean m12545n() {
        return (this.flags & 8) != 0;
    }

    /* renamed from: o */
    public final boolean m12546o() {
        return (this.flags & 32) != 0;
    }

    /* renamed from: p */
    public final boolean m12547p() {
        return (this.flags & 16) != 0;
    }

    /* renamed from: q */
    public final boolean m12548q() {
        return (this.flags & 1) != 0;
    }

    /* renamed from: r */
    public final boolean m12549r() {
        if (this.owner != null) {
            C53417c c53417c = this.anchor;
            if (c53417c != null ? c53417c.m167374b() : false) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: s */
    public final EnumC53475o0 m12550s(Object value) {
        EnumC53475o0 enumC53475o0Mo12342m;
        InterfaceC53516y1 interfaceC53516y1 = this.owner;
        return (interfaceC53516y1 == null || (enumC53475o0Mo12342m = interfaceC53516y1.mo12342m(this, value)) == null) ? EnumC53475o0.IGNORED : enumC53475o0Mo12342m;
    }

    /* renamed from: t */
    public final boolean m12551t() {
        return this.trackedDependencies != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0065, code lost:
    
        return true;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006c  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m12552u(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 1
            if (r1 != 0) goto L8
            return r2
        L8:
            androidx.collection.n0<androidx.compose.runtime.e<?>, java.lang.Object> r3 = r0.trackedDependencies
            if (r3 != 0) goto Ld
            return r2
        Ld:
            boolean r4 = r1 instanceof androidx.compose.runtime.InterfaceC3052e
            if (r4 == 0) goto L18
            androidx.compose.runtime.e r1 = (androidx.compose.runtime.InterfaceC3052e) r1
            boolean r0 = r0.m12537f(r1, r3)
            return r0
        L18:
            boolean r4 = r1 instanceof androidx.collection.AbstractC1790y0
            if (r4 == 0) goto L72
            androidx.collection.y0 r1 = (androidx.collection.AbstractC1790y0) r1
            boolean r4 = r1.m6298e()
            r5 = 0
            if (r4 == 0) goto L71
            java.lang.Object[] r4 = r1.elements
            long[] r1 = r1.metadata
            int r6 = r1.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L71
            r7 = r5
        L2f:
            r8 = r1[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L6c
            int r10 = r7 - r6
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r5
        L49:
            if (r12 >= r10) goto L6a
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.32E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L66
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r4[r13]
            boolean r14 = r13 instanceof androidx.compose.runtime.InterfaceC3052e
            if (r14 == 0) goto L65
            androidx.compose.runtime.e r13 = (androidx.compose.runtime.InterfaceC3052e) r13
            boolean r13 = r0.m12537f(r13, r3)
            if (r13 == 0) goto L66
        L65:
            return r2
        L66:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L49
        L6a:
            if (r10 != r11) goto L71
        L6c:
            if (r7 == r6) goto L71
            int r7 = r7 + 1
            goto L2f
        L71:
            return r5
        L72:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.C3054g.m12552u(java.lang.Object):boolean");
    }

    /* renamed from: v */
    public final void m12553v(@NotNull InterfaceC3052e<?> instance, Object value) {
        C1768n0<InterfaceC3052e<?>, Object> c1768n0 = this.trackedDependencies;
        if (c1768n0 == null) {
            c1768n0 = new C1768n0<>(0, 1, null);
            this.trackedDependencies = c1768n0;
        }
        c1768n0.m6177s(instance, value);
    }

    /* renamed from: w */
    public final boolean m12554w(@NotNull Object instance) {
        if (m12546o()) {
            return false;
        }
        C1762k0<Object> c1762k0 = this.trackedInstances;
        if (c1762k0 == null) {
            c1762k0 = new C1762k0<>(0, 1, null);
            this.trackedInstances = c1762k0;
        }
        return c1762k0.m6131p(instance, this.currentToken, -1) == this.currentToken;
    }

    /* renamed from: x */
    public final void m12555x() {
        InterfaceC53516y1 interfaceC53516y1 = this.owner;
        if (interfaceC53516y1 != null) {
            interfaceC53516y1.mo12332c(this);
        }
        this.owner = null;
        this.trackedInstances = null;
        this.trackedDependencies = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m12556y() {
        /*
            r17 = this;
            r1 = r17
            n0.y1 r0 = r1.owner
            if (r0 == 0) goto L60
            androidx.collection.k0<java.lang.Object> r2 = r1.trackedInstances
            if (r2 == 0) goto L60
            r3 = 1
            r1.m12531F(r3)
            r3 = 0
            java.lang.Object[] r4 = r2.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String     // Catch: java.lang.Throwable -> L4b
            int[] r5 = r2.values     // Catch: java.lang.Throwable -> L4b
            long[] r2 = r2.metadata     // Catch: java.lang.Throwable -> L4b
            int r6 = r2.length     // Catch: java.lang.Throwable -> L4b
            int r6 = r6 + (-2)
            if (r6 < 0) goto L58
            r7 = r3
        L1b:
            r8 = r2[r7]     // Catch: java.lang.Throwable -> L4b
            long r10 = ~r8     // Catch: java.lang.Throwable -> L4b
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L53
            int r10 = r7 - r6
            int r10 = ~r10     // Catch: java.lang.Throwable -> L4b
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r3
        L35:
            if (r12 >= r10) goto L51
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.32E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L4d
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r4[r13]     // Catch: java.lang.Throwable -> L4b
            r13 = r5[r13]     // Catch: java.lang.Throwable -> L4b
            r0.mo12330a(r14)     // Catch: java.lang.Throwable -> L4b
            goto L4d
        L4b:
            r0 = move-exception
            goto L5c
        L4d:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L35
        L51:
            if (r10 != r11) goto L58
        L53:
            if (r7 == r6) goto L58
            int r7 = r7 + 1
            goto L1b
        L58:
            r1.m12531F(r3)
            return
        L5c:
            r1.m12531F(r3)
            throw r0
        L60:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.C3054g.m12556y():void");
    }

    /* renamed from: z */
    public final void m12557z() {
        m12532G(true);
    }
}
