package androidx.compose.material3;

import androidx.collection.AbstractC1765m;
import androidx.collection.C1747d0;
import androidx.collection.C1767n;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42765n;

/* compiled from: TimePicker.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a6\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a?\u0010\r\u001a\u00020\u0007*\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a\"\u0014\u0010\u001d\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001a\"\u0014\u0010\u001f\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001a\"\u0014\u0010!\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001a\"\u0014\u0010\"\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001a\"\u0014\u0010#\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001a\"\u0014\u0010$\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001a\"\u0014\u0010%\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001a\"\u0014\u0010'\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001a\"\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*\"\u0014\u0010-\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010*\"\u0014\u0010/\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010*\"\u0014\u00101\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010\u001a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00068²\u0006\f\u00102\u001a\u00020\u000b8\nX\u008a\u0084\u0002²\u0006\u000e\u00104\u001a\u0002038\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00105\u001a\u0002038\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0006\u001a\u0002068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00107\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/material3/v1;", "", "x", "y", "maxDist", "Ll2/n;", "center", "", "g", "(Landroidx/compose/material3/v1;FFFJ)V", "Landroidx/compose/material3/a;", "", "autoSwitchToMinute", "h", "(Landroidx/compose/material3/a;FFFZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x1", "y1", "", "x2", "y2", PhoneLaunchActivity.TAG, "(FFII)F", "e", "(FF)F", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "OuterCircleSizeRadius", "b", "InnerCircleRadius", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "ClockDisplayBottomMargin", "d", "ClockFaceBottomMargin", "DisplaySeparatorWidth", "SupportLabelTop", "TimeInputBottomPadding", "MaxDistance", "i", "MinimumInteractiveSize", "Landroidx/collection/m;", "j", "Landroidx/collection/m;", "Minutes", "k", "Hours", "l", "ExtraHours", "m", "PeriodToggleMargin", "a11yServicesEnabled", "Ld2/q0;", "hourValue", "minuteValue", "Ld1/g;", "parentCenter", "material3_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.t1 */
/* loaded from: classes.dex */
public final class C3000t1 {

    /* renamed from: d */
    public static final float f17462d;

    /* renamed from: e */
    public static final float f17463e;

    /* renamed from: g */
    public static final float f17465g;

    /* renamed from: k */
    @NotNull
    public static final AbstractC1765m f17469k;

    /* renamed from: l */
    @NotNull
    public static final AbstractC1765m f17470l;

    /* renamed from: m */
    public static final float f17471m;

    /* renamed from: a */
    public static final float f17459a = C42759h.m134762p(101);

    /* renamed from: b */
    public static final float f17460b = C42759h.m134762p(69);

    /* renamed from: c */
    public static final float f17461c = C42759h.m134762p(36);

    /* renamed from: f */
    public static final float f17464f = C42759h.m134762p(7);

    /* renamed from: h */
    public static final float f17466h = C42759h.m134762p(74);

    /* renamed from: i */
    public static final float f17467i = C42759h.m134762p(48);

    /* renamed from: j */
    @NotNull
    public static final AbstractC1765m f17468j = C1767n.m6165a(0, 5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55);

    /* compiled from: TimePicker.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.material3.TimePickerKt", m123675f = "TimePicker.kt", m123676l = {894, 897}, m123677m = "onTap-rOwcSBo")
    /* renamed from: androidx.compose.material3.t1$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f17472d;

        /* renamed from: e */
        public boolean f17473e;

        /* renamed from: f */
        public /* synthetic */ Object f17474f;

        /* renamed from: g */
        public int f17475g;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f17474f = obj;
            this.f17475g |= Integer.MIN_VALUE;
            return C3000t1.m12058h(null, 0.0f, 0.0f, 0.0f, false, 0L, this);
        }
    }

    static {
        float f14 = 24;
        f17462d = C42759h.m134762p(f14);
        f17463e = C42759h.m134762p(f14);
        f17465g = C42759h.m134762p(f14);
        AbstractC1765m abstractC1765mM6165a = C1767n.m6165a(12, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11);
        f17469k = abstractC1765mM6165a;
        C1747d0 c1747d0 = new C1747d0(abstractC1765mM6165a.get_size());
        int[] iArr = abstractC1765mM6165a.content;
        int i14 = abstractC1765mM6165a._size;
        for (int i15 = 0; i15 < i14; i15++) {
            c1747d0.m6024i((iArr[i15] % 12) + 12);
        }
        f17470l = c1747d0;
        f17471m = C42759h.m134762p(12);
    }

    /* renamed from: e */
    public static final float m12055e(float f14, float f15) {
        float fAtan2 = ((float) Math.atan2(f14, f15)) - 1.5707964f;
        return fAtan2 < 0.0f ? fAtan2 + 6.2831855f : fAtan2;
    }

    /* renamed from: f */
    public static final float m12056f(float f14, float f15, int i14, int i15) {
        return (float) Math.hypot(i14 - f14, i15 - f15);
    }

    /* renamed from: g */
    public static final void m12057g(InterfaceC3006v1 interfaceC3006v1, float f14, float f15, float f16, long j14) {
        if (C3003u1.m12072d(interfaceC3006v1.mo11537d(), C3003u1.INSTANCE.m12075a()) && interfaceC3006v1.mo11541h()) {
            interfaceC3006v1.mo11535b(m12056f(f14, f15, C42765n.m134810j(j14), C42765n.m134811k(j14)) < f16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m12058h(androidx.compose.material3.C2921a r11, float r12, float r13, float r14, boolean r15, long r16, kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.C3000t1.m12058h(androidx.compose.material3.a, float, float, float, boolean, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
