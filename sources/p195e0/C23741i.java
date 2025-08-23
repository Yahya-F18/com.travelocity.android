package p195e0;

import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p724x1.TextLayoutResult;

/* compiled from: SelectionController.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0010\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0010B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m122960d2 = {"Le0/i;", "", "Landroidx/compose/ui/layout/w;", "layoutCoordinates", "Lx1/o0;", "textLayoutResult", "<init>", "(Landroidx/compose/ui/layout/w;Lx1/o0;)V", "", "start", "end", "Landroidx/compose/ui/graphics/l1;", "e", "(II)Landroidx/compose/ui/graphics/l1;", "b", "(Landroidx/compose/ui/layout/w;Lx1/o0;)Le0/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/layout/w;", "d", "()Landroidx/compose/ui/layout/w;", "Lx1/o0;", "g", "()Lx1/o0;", "", PhoneLaunchActivity.TAG, "()Z", "shouldClip", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: e0.i */
/* loaded from: classes.dex */
public class C23741i {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f83212d = 8;

    /* renamed from: e */
    @NotNull
    public static final C23741i f83213e = new C23741i(null, null);

    /* renamed from: a, reason: from kotlin metadata */
    public final InterfaceC3348w layoutCoordinates;

    /* renamed from: b, reason: from kotlin metadata */
    public final TextLayoutResult textLayoutResult;

    /* compiled from: SelectionController.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Le0/i$a;", "", "<init>", "()V", "Le0/i;", "Empty", "Le0/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le0/i;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: e0.i$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C23741i m69790a() {
            return C23741i.f83213e;
        }

        public Companion() {
        }
    }

    public C23741i(InterfaceC3348w interfaceC3348w, TextLayoutResult textLayoutResult) {
        this.layoutCoordinates = interfaceC3348w;
        this.textLayoutResult = textLayoutResult;
    }

    /* renamed from: c */
    public static /* synthetic */ C23741i m69784c(C23741i c23741i, InterfaceC3348w interfaceC3348w, TextLayoutResult textLayoutResult, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i14 & 1) != 0) {
            interfaceC3348w = c23741i.layoutCoordinates;
        }
        if ((i14 & 2) != 0) {
            textLayoutResult = c23741i.textLayoutResult;
        }
        return c23741i.m69785b(interfaceC3348w, textLayoutResult);
    }

    @NotNull
    /* renamed from: b */
    public final C23741i m69785b(InterfaceC3348w layoutCoordinates, TextLayoutResult textLayoutResult) {
        return new C23741i(layoutCoordinates, textLayoutResult);
    }

    /* renamed from: d, reason: from getter */
    public final InterfaceC3348w getLayoutCoordinates() {
        return this.layoutCoordinates;
    }

    /* renamed from: e */
    public InterfaceC3195l1 m69787e(int start, int end) {
        TextLayoutResult textLayoutResult = this.textLayoutResult;
        if (textLayoutResult != null) {
            return textLayoutResult.m257714z(start, end);
        }
        return null;
    }

    /* renamed from: f */
    public boolean m69788f() {
        TextLayoutResult textLayoutResult = this.textLayoutResult;
        return (textLayoutResult == null || C33529t.m99599g(textLayoutResult.getLayoutInput().getOverflow(), C33529t.INSTANCE.m99605c()) || !textLayoutResult.m257698i()) ? false : true;
    }

    /* renamed from: g, reason: from getter */
    public final TextLayoutResult getTextLayoutResult() {
        return this.textLayoutResult;
    }
}
