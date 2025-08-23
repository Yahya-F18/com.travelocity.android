package p196e1;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p196e1.C23810b;

/* compiled from: Connector.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0016\u0018\u0000  2\u00020\u0001:\u0002\u0011\u0016B;\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fB!\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0010ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u001d\u0010\b\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006!"}, m122960d2 = {"Le1/h;", "", "Le1/c;", "source", "destination", "transformSource", "transformDestination", "Le1/n;", "renderIntent", "", "transform", "<init>", "(Le1/c;Le1/c;Le1/c;Le1/c;I[FLkotlin/jvm/internal/DefaultConstructorMarker;)V", CancelUrlParams.intent, "(Le1/c;Le1/c;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/graphics/Color;", "color", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)J", "Le1/c;", "getSource", "()Le1/c;", "b", "getDestination", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "I", "getRenderIntent-uksYyKA", "()I", PhoneLaunchActivity.TAG, "[F", "g", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e1.h */
/* loaded from: classes.dex */
public class C23816h {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC23811c source;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC23811c destination;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC23811c transformSource;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC23811c transformDestination;

    /* renamed from: e, reason: from kotlin metadata */
    public final int renderIntent;

    /* renamed from: f, reason: from kotlin metadata */
    public final float[] transform;

    /* compiled from: Connector.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ,\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, m122960d2 = {"Le1/h$a;", "", "<init>", "()V", "Le1/c;", "source", "Le1/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Le1/c;)Le1/h;", "destination", "Le1/n;", CancelUrlParams.intent, "", "b", "(Le1/c;Le1/c;I)[F", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: e1.h$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final float[] m70016b(AbstractC23811c source, AbstractC23811c destination, int intent) {
            if (!C23822n.m70029e(intent, C23822n.INSTANCE.m70030a())) {
                return null;
            }
            long model = source.getModel();
            C23810b.Companion companion = C23810b.INSTANCE;
            boolean zM69957e = C23810b.m69957e(model, companion.m69962b());
            boolean zM69957e2 = C23810b.m69957e(destination.getModel(), companion.m69962b());
            if (zM69957e && zM69957e2) {
                return null;
            }
            if (!zM69957e && !zM69957e2) {
                return null;
            }
            if (!zM69957e) {
                source = destination;
            }
            Intrinsics.m123813h(source, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
            C23832x c23832x = (C23832x) source;
            float[] fArrM70087c = zM69957e ? c23832x.getWhitePoint().m70087c() : C23819k.f83513a.m70022c();
            float[] fArrM70087c2 = zM69957e2 ? c23832x.getWhitePoint().m70087c() : C23819k.f83513a.m70022c();
            return new float[]{fArrM70087c[0] / fArrM70087c2[0], fArrM70087c[1] / fArrM70087c2[1], fArrM70087c[2] / fArrM70087c2[2]};
        }

        @NotNull
        /* renamed from: c */
        public final C23816h m70017c(@NotNull AbstractC23811c source) {
            return new C89646a(source, C23822n.INSTANCE.m70032c());
        }

        public Companion() {
        }

        /* compiled from: Connector.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0010ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0006"}, m122960d2 = {"e1/h$a$a", "Le1/h;", "Landroidx/compose/ui/graphics/Color;", "color", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)J", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: e1.h$a$a, reason: collision with other inner class name */
        public static final class C89646a extends C23816h {
            public C89646a(AbstractC23811c abstractC23811c, int i14) {
                super(abstractC23811c, abstractC23811c, i14, null);
            }

            @Override // p196e1.C23816h
            /* renamed from: a */
            public long mo70014a(long color) {
                return color;
            }
        }
    }

    /* compiled from: Connector.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0010ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, m122960d2 = {"Le1/h$b;", "Le1/h;", "Le1/x;", "mSource", "mDestination", "Le1/n;", CancelUrlParams.intent, "<init>", "(Le1/x;Le1/x;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/graphics/Color;", "color", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)J", "source", "destination", "", "b", "(Le1/x;Le1/x;I)[F", "h", "Le1/x;", "i", "j", "[F", "mTransform", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: e1.h$b */
    public static final class b extends C23816h {

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public final C23832x mSource;

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final C23832x mDestination;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final float[] mTransform;

        public /* synthetic */ b(C23832x c23832x, C23832x c23832x2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(c23832x, c23832x2, i14);
        }

        @Override // p196e1.C23816h
        /* renamed from: a */
        public long mo70014a(long color) {
            float fM13127u = Color.m13127u(color);
            float fM13126t = Color.m13126t(color);
            float fM13124r = Color.m13124r(color);
            float fM13123q = Color.m13123q(color);
            float fMo13542a = (float) this.mSource.getEotfFunc().mo13542a(fM13127u);
            float fMo13542a2 = (float) this.mSource.getEotfFunc().mo13542a(fM13126t);
            float fMo13542a3 = (float) this.mSource.getEotfFunc().mo13542a(fM13124r);
            float[] fArr = this.mTransform;
            return ColorKt.Color((float) this.mDestination.getOetfFunc().mo13542a((fArr[0] * fMo13542a) + (fArr[3] * fMo13542a2) + (fArr[6] * fMo13542a3)), (float) this.mDestination.getOetfFunc().mo13542a((fArr[1] * fMo13542a) + (fArr[4] * fMo13542a2) + (fArr[7] * fMo13542a3)), (float) this.mDestination.getOetfFunc().mo13542a((fArr[2] * fMo13542a) + (fArr[5] * fMo13542a2) + (fArr[8] * fMo13542a3)), fM13123q, this.mDestination);
        }

        /* renamed from: b */
        public final float[] m70018b(C23832x source, C23832x destination, int intent) {
            if (C23812d.m69976f(source.getWhitePoint(), destination.getWhitePoint())) {
                return C23812d.m69982l(destination.getInverseTransform(), source.getTransform());
            }
            float[] transform = source.getTransform();
            float[] inverseTransform = destination.getInverseTransform();
            float[] fArrM70087c = source.getWhitePoint().m70087c();
            float[] fArrM70087c2 = destination.getWhitePoint().m70087c();
            WhitePoint whitePoint = source.getWhitePoint();
            C23819k c23819k = C23819k.f83513a;
            if (!C23812d.m69976f(whitePoint, c23819k.m70021b())) {
                float[] transform2 = AbstractC23808a.INSTANCE.m69945a().getTransform();
                float[] fArrM70022c = c23819k.m70022c();
                float[] fArrCopyOf = Arrays.copyOf(fArrM70022c, fArrM70022c.length);
                Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(this, size)");
                transform = C23812d.m69982l(C23812d.m69975e(transform2, fArrM70087c, fArrCopyOf), source.getTransform());
            }
            if (!C23812d.m69976f(destination.getWhitePoint(), c23819k.m70021b())) {
                float[] transform3 = AbstractC23808a.INSTANCE.m69945a().getTransform();
                float[] fArrM70022c2 = c23819k.m70022c();
                float[] fArrCopyOf2 = Arrays.copyOf(fArrM70022c2, fArrM70022c2.length);
                Intrinsics.checkNotNullExpressionValue(fArrCopyOf2, "copyOf(this, size)");
                inverseTransform = C23812d.m69981k(C23812d.m69982l(C23812d.m69975e(transform3, fArrM70087c2, fArrCopyOf2), destination.getTransform()));
            }
            if (C23822n.m70029e(intent, C23822n.INSTANCE.m70030a())) {
                transform = C23812d.m69983m(new float[]{fArrM70087c[0] / fArrM70087c2[0], fArrM70087c[1] / fArrM70087c2[1], fArrM70087c[2] / fArrM70087c2[2]}, transform);
            }
            return C23812d.m69982l(inverseTransform, transform);
        }

        public b(C23832x c23832x, C23832x c23832x2, int i14) {
            super(c23832x, c23832x2, c23832x, c23832x2, i14, null, null);
            this.mSource = c23832x;
            this.mDestination = c23832x2;
            this.mTransform = m70018b(c23832x, c23832x2, i14);
        }
    }

    public /* synthetic */ C23816h(AbstractC23811c abstractC23811c, AbstractC23811c abstractC23811c2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC23811c, abstractC23811c2, i14);
    }

    /* renamed from: a */
    public long mo70014a(long color) {
        float fM13127u = Color.m13127u(color);
        float fM13126t = Color.m13126t(color);
        float fM13124r = Color.m13124r(color);
        float fM13123q = Color.m13123q(color);
        long jMo69949j = this.transformSource.mo69949j(fM13127u, fM13126t, fM13124r);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jMo69949j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jMo69949j & 4294967295L));
        float fMo69951m = this.transformSource.mo69951m(fM13127u, fM13126t, fM13124r);
        float[] fArr = this.transform;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fMo69951m *= fArr[2];
        }
        float f14 = fIntBitsToFloat;
        return this.transformDestination.mo69952n(f14, fIntBitsToFloat2, fMo69951m, fM13123q, this.destination);
    }

    public /* synthetic */ C23816h(AbstractC23811c abstractC23811c, AbstractC23811c abstractC23811c2, AbstractC23811c abstractC23811c3, AbstractC23811c abstractC23811c4, int i14, float[] fArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC23811c, abstractC23811c2, abstractC23811c3, abstractC23811c4, i14, fArr);
    }

    public C23816h(AbstractC23811c abstractC23811c, AbstractC23811c abstractC23811c2, AbstractC23811c abstractC23811c3, AbstractC23811c abstractC23811c4, int i14, float[] fArr) {
        this.source = abstractC23811c;
        this.destination = abstractC23811c2;
        this.transformSource = abstractC23811c3;
        this.transformDestination = abstractC23811c4;
        this.renderIntent = i14;
        this.transform = fArr;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C23816h(AbstractC23811c abstractC23811c, AbstractC23811c abstractC23811c2, int i14) {
        long model = abstractC23811c.getModel();
        C23810b.Companion companion = C23810b.INSTANCE;
        this(abstractC23811c, abstractC23811c2, C23810b.m69957e(model, companion.m69962b()) ? C23812d.m69974d(abstractC23811c, C23819k.f83513a.m70021b(), null, 2, null) : abstractC23811c, C23810b.m69957e(abstractC23811c2.getModel(), companion.m69962b()) ? C23812d.m69974d(abstractC23811c2, C23819k.f83513a.m70021b(), null, 2, null) : abstractC23811c2, i14, INSTANCE.m70016b(abstractC23811c, abstractC23811c2, i14), null);
    }
}
