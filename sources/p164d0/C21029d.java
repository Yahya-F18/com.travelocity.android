package p164d0;

import androidx.compose.foundation.text.C2396i1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;
import p724x1.C81433t0;
import p724x1.C81435u0;

/* compiled from: TextUndoOperation.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001\u0014BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001d\u0010\b\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0012\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\t\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b\u0014\u0010 R\u0017\u0010%\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\"\u001a\u0004\b#\u0010$R\u0011\u0010(\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010'\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006)"}, m122960d2 = {"Ld0/d;", "", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "preText", "postText", "Lx1/t0;", "preSelection", "postSelection", "", "timeInMillis", "", "canMerge", "<init>", "(ILjava/lang/String;Ljava/lang/String;JJJZLkotlin/jvm/internal/DefaultConstructorMarker;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "d", "()I", "b", "Ljava/lang/String;", "h", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "J", "g", "()J", "e", "j", "Z", "()Z", "Ld0/b;", "Ld0/b;", "i", "()Ld0/b;", "textEditType", "Ld0/a;", "()Ld0/a;", "deletionType", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: d0.d */
/* loaded from: classes.dex */
public final class C21029d {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: j */
    @NotNull
    public static final InterfaceC81233k<C21029d, Object> f72546j = new a();

    /* renamed from: a, reason: from kotlin metadata */
    public final int index;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String preText;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String postText;

    /* renamed from: d, reason: from kotlin metadata */
    public final long preSelection;

    /* renamed from: e, reason: from kotlin metadata */
    public final long postSelection;

    /* renamed from: f, reason: from kotlin metadata */
    public final long timeInMillis;

    /* renamed from: g, reason: from kotlin metadata */
    public final boolean canMerge;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final EnumC21027b textEditType;

    /* compiled from: TextUndoOperation.kt */
    @Metadata(m122959d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"d0/d$a", "Lx0/k;", "Ld0/d;", "", "Lx0/m;", "value", "b", "(Lx0/m;Ld0/d;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Ld0/d;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: d0.d$a */
    public static final class a implements InterfaceC81233k<C21029d, Object> {
        @Override // p723x0.InterfaceC81233k
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C21029d restore(@NotNull Object value) {
            Intrinsics.m123813h(value, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List list = (List) value;
            Object obj = list.get(0);
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj).intValue();
            Object obj2 = list.get(1);
            Intrinsics.m123813h(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = list.get(2);
            Intrinsics.m123813h(obj3, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj3;
            Object obj4 = list.get(3);
            Intrinsics.m123813h(obj4, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue2 = ((Integer) obj4).intValue();
            Object obj5 = list.get(4);
            Intrinsics.m123813h(obj5, "null cannot be cast to non-null type kotlin.Int");
            long jM257778b = C81435u0.m257778b(iIntValue2, ((Integer) obj5).intValue());
            Object obj6 = list.get(5);
            Intrinsics.m123813h(obj6, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue3 = ((Integer) obj6).intValue();
            Object obj7 = list.get(6);
            Intrinsics.m123813h(obj7, "null cannot be cast to non-null type kotlin.Int");
            long jM257778b2 = C81435u0.m257778b(iIntValue3, ((Integer) obj7).intValue());
            Object obj8 = list.get(7);
            Intrinsics.m123813h(obj8, "null cannot be cast to non-null type kotlin.Long");
            return new C21029d(iIntValue, (String) obj2, str, jM257778b, jM257778b2, ((Long) obj8).longValue(), false, 64, null);
        }

        @Override // p723x0.InterfaceC81233k
        @NotNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Object save(@NotNull InterfaceC81235m interfaceC81235m, @NotNull C21029d c21029d) {
            return C41063f.m123530q(Integer.valueOf(c21029d.getIndex()), c21029d.getPreText(), c21029d.getPostText(), Integer.valueOf(C81433t0.m257767n(c21029d.getPreSelection())), Integer.valueOf(C81433t0.m257762i(c21029d.getPreSelection())), Integer.valueOf(C81433t0.m257767n(c21029d.getPostSelection())), Integer.valueOf(C81433t0.m257762i(c21029d.getPostSelection())), Long.valueOf(c21029d.getTimeInMillis()));
        }
    }

    /* compiled from: TextUndoOperation.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Ld0/d$b;", "", "<init>", "()V", "Lx0/k;", "Ld0/d;", "Saver", "Lx0/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx0/k;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: d0.d$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC81233k<C21029d, Object> m61634a() {
            return C21029d.f72546j;
        }

        public Companion() {
        }
    }

    public /* synthetic */ C21029d(int i14, String str, String str2, long j14, long j15, long j16, boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, str, str2, j14, j15, j16, z14);
    }

    /* renamed from: b, reason: from getter */
    public final boolean getCanMerge() {
        return this.canMerge;
    }

    @NotNull
    /* renamed from: c */
    public final EnumC21026a m61624c() {
        return this.textEditType != EnumC21027b.Delete ? EnumC21026a.NotByUser : !C81433t0.m257761h(this.postSelection) ? EnumC21026a.NotByUser : C81433t0.m257761h(this.preSelection) ? C81433t0.m257767n(this.preSelection) > C81433t0.m257767n(this.postSelection) ? EnumC21026a.Start : EnumC21026a.End : (C81433t0.m257767n(this.preSelection) == C81433t0.m257767n(this.postSelection) && C81433t0.m257767n(this.preSelection) == this.index) ? EnumC21026a.Inner : EnumC21026a.NotByUser;
    }

    /* renamed from: d, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* renamed from: e, reason: from getter */
    public final long getPostSelection() {
        return this.postSelection;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getPostText() {
        return this.postText;
    }

    /* renamed from: g, reason: from getter */
    public final long getPreSelection() {
        return this.preSelection;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getPreText() {
        return this.preText;
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final EnumC21027b getTextEditType() {
        return this.textEditType;
    }

    /* renamed from: j, reason: from getter */
    public final long getTimeInMillis() {
        return this.timeInMillis;
    }

    public C21029d(int i14, String str, String str2, long j14, long j15, long j16, boolean z14) {
        this.index = i14;
        this.preText = str;
        this.postText = str2;
        this.preSelection = j14;
        this.postSelection = j15;
        this.timeInMillis = j16;
        this.canMerge = z14;
        if (str.length() == 0 && str2.length() == 0) {
            throw new IllegalArgumentException("Either pre or post text must not be empty");
        }
        this.textEditType = (str.length() != 0 || str2.length() <= 0) ? (str.length() <= 0 || str2.length() != 0) ? EnumC21027b.Replace : EnumC21027b.Delete : EnumC21027b.Insert;
    }

    public /* synthetic */ C21029d(int i14, String str, String str2, long j14, long j15, long j16, boolean z14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, str, str2, j14, j15, (i15 & 32) != 0 ? C2396i1.m9038a() : j16, (i15 & 64) != 0 ? true : z14, null);
    }
}
