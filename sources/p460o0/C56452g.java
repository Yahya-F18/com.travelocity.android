package p460o0;

import androidx.compose.runtime.SlotWriter;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.Arrays;
import java.util.NoSuchElementException;
import kotlin.C53476o1;
import kotlin.Deprecated;
import kotlin.InterfaceC53420c2;
import kotlin.InterfaceC53427e;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: Operations.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0000\u0018\u0000 I2\u00020\u0001:\u0003037B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u000fJ\u001e\u0010\u0017\u001a\u00020\u00042\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u000fJ\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001aJ\r\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0010¢\u0006\u0004\b \u0010\u001fJ\u0015\u0010\"\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u0000¢\u0006\u0004\b\"\u0010#J)\u0010*\u001a\u00020\t2\n\u0010%\u001a\u0006\u0012\u0002\b\u00030$2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0017¢\u0006\u0004\b-\u0010.R\u001e\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00104R\u001e\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<0/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u00104R\u0016\u0010C\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u00104R\u0016\u0010E\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u00104R\u0011\u0010H\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\bF\u0010G\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006J"}, m122960d2 = {"Lo0/g;", "Lo0/h;", "<init>", "()V", "", "currentSize", "requiredSize", "o", "(II)I", "", "p", "(I)V", "q", "paramCount", "n", "(I)I", "Lo0/d;", Defaults.ABLY_VERSION_PARAM, "()Lo0/d;", "Lo0/d$q;", "parameter", "z", "Lo0/d$t;", "A", "", "t", "()Z", "u", "m", "operation", "y", "(Lo0/d;)V", "x", "other", "w", "(Lo0/g;)V", "Ln0/e;", "applier", "Landroidx/compose/runtime/j;", "slots", "Ln0/c2;", "rememberManager", "r", "(Ln0/e;Landroidx/compose/runtime/j;Ln0/c2;)V", "", "toString", "()Ljava/lang/String;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "[Lo0/d;", "opCodes", "b", "I", "opCodesSize", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "[I", "intArgs", "d", "intArgsSize", "", "e", "[Ljava/lang/Object;", "objectArgs", PhoneLaunchActivity.TAG, "objectArgsSize", "g", "pushedIntMask", "h", "pushedObjectMask", "s", "()I", "size", "i", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o0.g */
/* loaded from: classes.dex */
public final class C56452g extends AbstractC56453h {

    /* renamed from: j */
    public static final int f223739j = 8;

    /* renamed from: b, reason: from kotlin metadata */
    public int opCodesSize;

    /* renamed from: d, reason: from kotlin metadata */
    public int intArgsSize;

    /* renamed from: f, reason: from kotlin metadata */
    public int objectArgsSize;

    /* renamed from: g, reason: from kotlin metadata */
    public int pushedIntMask;

    /* renamed from: h, reason: from kotlin metadata */
    public int pushedObjectMask;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public AbstractC56449d[] opCodes = new AbstractC56449d[16];

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public int[] intArgs = new int[16];

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Object[] objectArgs = new Object[16];

    /* compiled from: Operations.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0017\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, m122960d2 = {"Lo0/g$b;", "Lo0/e;", "<init>", "(Lo0/g;)V", "", "d", "()Z", "Lo0/d$q;", "parameter", "", "b", "(I)I", "T", "Lo0/d$t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/lang/Object;", "I", "opIdx", "intIdx", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "objIdx", "Lo0/d;", "()Lo0/d;", "operation", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: o0.g$b */
    public final class b implements InterfaceC56450e {

        /* renamed from: a, reason: from kotlin metadata */
        public int opIdx;

        /* renamed from: b, reason: from kotlin metadata */
        public int intIdx;

        /* renamed from: c, reason: from kotlin metadata */
        public int objIdx;

        public b() {
        }

        @Override // p460o0.InterfaceC56450e
        /* renamed from: a */
        public <T> T mo175922a(int parameter) {
            return (T) C56452g.this.objectArgs[this.objIdx + parameter];
        }

        @Override // p460o0.InterfaceC56450e
        /* renamed from: b */
        public int mo175923b(int parameter) {
            return C56452g.this.intArgs[this.intIdx + parameter];
        }

        @NotNull
        /* renamed from: c */
        public final AbstractC56449d m175958c() {
            AbstractC56449d abstractC56449d = C56452g.this.opCodes[this.opIdx];
            Intrinsics.m123812g(abstractC56449d);
            return abstractC56449d;
        }

        /* renamed from: d */
        public final boolean m175959d() {
            if (this.opIdx >= C56452g.this.opCodesSize) {
                return false;
            }
            AbstractC56449d abstractC56449dM175958c = m175958c();
            this.intIdx += abstractC56449dM175958c.getInts();
            this.objIdx += abstractC56449dM175958c.getObjects();
            int i14 = this.opIdx + 1;
            this.opIdx = i14;
            return i14 < C56452g.this.opCodesSize;
        }
    }

    /* renamed from: A */
    public final int m175943A(int parameter) {
        return (this.objectArgsSize - m175953v().getObjects()) + parameter;
    }

    /* renamed from: m */
    public final void m175944m() {
        this.opCodesSize = 0;
        this.intArgsSize = 0;
        ArraysKt___ArraysJvmKt.m123164v(this.objectArgs, null, 0, this.objectArgsSize);
        this.objectArgsSize = 0;
    }

    /* renamed from: n */
    public final int m175945n(int paramCount) {
        if (paramCount == 0) {
            return 0;
        }
        return (-1) >>> (32 - paramCount);
    }

    /* renamed from: o */
    public final int m175946o(int currentSize, int requiredSize) {
        return C41123b.m123969g(currentSize + C41123b.m123974l(currentSize, 1024), requiredSize);
    }

    /* renamed from: p */
    public final void m175947p(int requiredSize) {
        int[] iArr = this.intArgs;
        int length = iArr.length;
        if (requiredSize > length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, m175946o(length, requiredSize));
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.intArgs = iArrCopyOf;
        }
    }

    /* renamed from: q */
    public final void m175948q(int requiredSize) {
        Object[] objArr = this.objectArgs;
        int length = objArr.length;
        if (requiredSize > length) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, m175946o(length, requiredSize));
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.objectArgs = objArrCopyOf;
        }
    }

    /* renamed from: r */
    public final void m175949r(@NotNull InterfaceC53427e<?> applier, @NotNull SlotWriter slots, @NotNull InterfaceC53420c2 rememberManager) {
        if (m175952u()) {
            b bVar = new b();
            do {
                bVar.m175958c().mo175912a(bVar, applier, slots, rememberManager);
            } while (bVar.m175959d());
        }
        m175944m();
    }

    /* renamed from: s, reason: from getter */
    public final int getOpCodesSize() {
        return this.opCodesSize;
    }

    /* renamed from: t */
    public final boolean m175951t() {
        return getOpCodesSize() == 0;
    }

    @Deprecated
    @NotNull
    public String toString() {
        return super.toString();
    }

    /* renamed from: u */
    public final boolean m175952u() {
        return getOpCodesSize() != 0;
    }

    /* renamed from: v */
    public final AbstractC56449d m175953v() {
        AbstractC56449d abstractC56449d = this.opCodes[this.opCodesSize - 1];
        Intrinsics.m123812g(abstractC56449d);
        return abstractC56449d;
    }

    /* renamed from: w */
    public final void m175954w(@NotNull C56452g other) {
        if (m175951t()) {
            throw new NoSuchElementException("Cannot pop(), because the stack is empty.");
        }
        AbstractC56449d[] abstractC56449dArr = this.opCodes;
        int i14 = this.opCodesSize - 1;
        this.opCodesSize = i14;
        AbstractC56449d abstractC56449d = abstractC56449dArr[i14];
        Intrinsics.m123812g(abstractC56449d);
        this.opCodes[this.opCodesSize] = null;
        other.m175956y(abstractC56449d);
        int i15 = this.objectArgsSize;
        int i16 = other.objectArgsSize;
        int iM175915d = abstractC56449d.getObjects();
        for (int i17 = 0; i17 < iM175915d; i17++) {
            i16--;
            i15--;
            Object[] objArr = other.objectArgs;
            Object[] objArr2 = this.objectArgs;
            objArr[i16] = objArr2[i15];
            objArr2[i15] = null;
        }
        int i18 = this.intArgsSize;
        int i19 = other.intArgsSize;
        int iM175913b = abstractC56449d.getInts();
        for (int i24 = 0; i24 < iM175913b; i24++) {
            i19--;
            i18--;
            int[] iArr = other.intArgs;
            int[] iArr2 = this.intArgs;
            iArr[i19] = iArr2[i18];
            iArr2[i18] = 0;
        }
        this.objectArgsSize -= abstractC56449d.getObjects();
        this.intArgsSize -= abstractC56449d.getInts();
    }

    /* renamed from: x */
    public final void m175955x(@NotNull AbstractC56449d operation) {
        if (!(operation.getInts() == 0 && operation.getObjects() == 0)) {
            C53476o1.m167579a("Cannot push " + operation + " without arguments because it expects " + operation.getInts() + " ints and " + operation.getObjects() + " objects.");
        }
        m175956y(operation);
    }

    /* renamed from: y */
    public final void m175956y(@NotNull AbstractC56449d operation) {
        this.pushedIntMask = 0;
        this.pushedObjectMask = 0;
        int i14 = this.opCodesSize;
        if (i14 == this.opCodes.length) {
            Object[] objArrCopyOf = Arrays.copyOf(this.opCodes, this.opCodesSize + C41123b.m123974l(i14, 1024));
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.opCodes = (AbstractC56449d[]) objArrCopyOf;
        }
        m175947p(this.intArgsSize + operation.getInts());
        m175948q(this.objectArgsSize + operation.getObjects());
        AbstractC56449d[] abstractC56449dArr = this.opCodes;
        int i15 = this.opCodesSize;
        this.opCodesSize = i15 + 1;
        abstractC56449dArr[i15] = operation;
        this.intArgsSize += operation.getInts();
        this.objectArgsSize += operation.getObjects();
    }

    /* renamed from: z */
    public final int m175957z(int parameter) {
        return (this.intArgsSize - m175953v().getInts()) + parameter;
    }

    /* compiled from: Operations.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\u000f\u001a\u00020\n\"\u0004\b\u0000\u0010\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\t\u001a\u00028\u0000ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0014\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, m122960d2 = {"Lo0/g$c;", "", "Lo0/g;", "stack", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo0/g;)Lo0/g;", "Lo0/d$q;", "parameter", "", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo0/g;II)V", "T", "Lo0/d$t;", "d", "(Lo0/g;ILjava/lang/Object;)V", "Lo0/d;", "b", "(Lo0/g;)Lo0/d;", "operation", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @JvmInline
    @SourceDebugExtension
    /* renamed from: o0.g$c */
    public static final class c {
        @NotNull
        /* renamed from: b */
        public static final AbstractC56449d m175961b(C56452g c56452g) {
            return c56452g.m175953v();
        }

        /* renamed from: c */
        public static final void m175962c(C56452g c56452g, int i14, int i15) {
            int i16 = 1 << i14;
            if (!((c56452g.pushedIntMask & i16) == 0)) {
                C53476o1.m167580b("Already pushed argument " + m175961b(c56452g).mo175916e(i14));
            }
            c56452g.pushedIntMask |= i16;
            c56452g.intArgs[c56452g.m175957z(i14)] = i15;
        }

        /* renamed from: d */
        public static final <T> void m175963d(C56452g c56452g, int i14, T t14) {
            int i15 = 1 << i14;
            if (!((c56452g.pushedObjectMask & i15) == 0)) {
                C53476o1.m167580b("Already pushed argument " + m175961b(c56452g).mo175917f(i14));
            }
            c56452g.pushedObjectMask |= i15;
            c56452g.objectArgs[c56452g.m175943A(i14)] = t14;
        }

        @NotNull
        /* renamed from: a */
        public static C56452g m175960a(@NotNull C56452g c56452g) {
            return c56452g;
        }
    }
}
