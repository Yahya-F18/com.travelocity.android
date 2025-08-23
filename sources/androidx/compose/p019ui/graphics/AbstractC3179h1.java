package androidx.compose.p019ui.graphics;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p165d1.C21065k;
import p165d1.C21066l;

/* compiled from: Outline.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0005\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/graphics/h1;", "", "<init>", "()V", "Ld1/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ld1/i;", "bounds", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/ui/graphics/h1$a;", "Landroidx/compose/ui/graphics/h1$b;", "Landroidx/compose/ui/graphics/h1$c;", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.h1 */
/* loaded from: classes.dex */
public abstract class AbstractC3179h1 {

    /* compiled from: Outline.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u000b¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/graphics/h1$a;", "Landroidx/compose/ui/graphics/h1;", "Landroidx/compose/ui/graphics/l1;", "path", "<init>", "(Landroidx/compose/ui/graphics/l1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/graphics/l1;", "b", "()Landroidx/compose/ui/graphics/l1;", "Ld1/i;", "()Ld1/i;", "bounds", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.graphics.h1$a */
    public static final class a extends AbstractC3179h1 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC3195l1 path;

        public a(@NotNull InterfaceC3195l1 interfaceC3195l1) {
            super(null);
            this.path = interfaceC3195l1;
        }

        @Override // androidx.compose.p019ui.graphics.AbstractC3179h1
        @NotNull
        /* renamed from: a */
        public C21063i getRect() {
            return this.path.getBounds();
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final InterfaceC3195l1 getPath() {
            return this.path;
        }
    }

    /* compiled from: Outline.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/ui/graphics/h1$b;", "Landroidx/compose/ui/graphics/h1;", "Ld1/i;", "rect", "<init>", "(Ld1/i;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ld1/i;", "b", "()Ld1/i;", "bounds", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.graphics.h1$b */
    public static final class b extends AbstractC3179h1 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C21063i rect;

        public b(@NotNull C21063i c21063i) {
            super(null);
            this.rect = c21063i;
        }

        @Override // androidx.compose.p019ui.graphics.AbstractC3179h1
        @NotNull
        /* renamed from: a, reason: from getter */
        public C21063i getRect() {
            return this.rect;
        }

        @NotNull
        /* renamed from: b */
        public final C21063i m13349b() {
            return this.rect;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof b) && Intrinsics.m123810e(this.rect, ((b) other).rect);
        }

        public int hashCode() {
            return this.rect.hashCode();
        }
    }

    /* compiled from: Outline.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Landroidx/compose/ui/graphics/h1$c;", "Landroidx/compose/ui/graphics/h1;", "Ld1/k;", "roundRect", "<init>", "(Ld1/k;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ld1/k;", "b", "()Ld1/k;", "Landroidx/compose/ui/graphics/l1;", "Landroidx/compose/ui/graphics/l1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/compose/ui/graphics/l1;", "roundRectPath", "Ld1/i;", "()Ld1/i;", "bounds", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.graphics.h1$c */
    public static final class c extends AbstractC3179h1 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C21065k roundRect;

        /* renamed from: b, reason: from kotlin metadata */
        public final InterfaceC3195l1 roundRectPath;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(@NotNull C21065k c21065k) {
            super(0 == true ? 1 : 0);
            InterfaceC3195l1 interfaceC3195l1 = null;
            this.roundRect = c21065k;
            if (!C21066l.m61959e(c21065k)) {
                InterfaceC3195l1 interfaceC3195l1M13537a = C3213q.m13537a();
                InterfaceC3195l1.m13487r(interfaceC3195l1M13537a, c21065k, null, 2, null);
                interfaceC3195l1 = interfaceC3195l1M13537a;
            }
            this.roundRectPath = interfaceC3195l1;
        }

        @Override // androidx.compose.p019ui.graphics.AbstractC3179h1
        @NotNull
        /* renamed from: a */
        public C21063i getRect() {
            return C21066l.m61958d(this.roundRect);
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final C21065k getRoundRect() {
            return this.roundRect;
        }

        /* renamed from: c, reason: from getter */
        public final InterfaceC3195l1 getRoundRectPath() {
            return this.roundRectPath;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof c) && Intrinsics.m123810e(this.roundRect, ((c) other).roundRect);
        }

        public int hashCode() {
            return this.roundRect.hashCode();
        }
    }

    public /* synthetic */ AbstractC3179h1(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* renamed from: a */
    public abstract C21063i getRect();

    public AbstractC3179h1() {
    }
}
