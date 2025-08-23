package androidx.constraintlayout.compose;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.ParentDataModifier;
import androidx.compose.p019ui.platform.AbstractC3527s1;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;

/* compiled from: ConstraintLayout.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002!\"B\t\b\u0001¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\b\u001a\u00060\u0007R\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J4\u0010\u0012\u001a\u00020\f*\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000e¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0016\u001a\b\u0018\u00010\u0007R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006#"}, m122960d2 = {"Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "Landroidx/constraintlayout/compose/j;", "<init>", "()V", "Landroidx/constraintlayout/compose/g;", "p", "()Landroidx/constraintlayout/compose/g;", "Landroidx/constraintlayout/compose/ConstraintLayoutScope$a;", "q", "()Landroidx/constraintlayout/compose/ConstraintLayoutScope$a;", "", "m", "Landroidx/compose/ui/Modifier;", "ref", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/f;", "Lkotlin/ExtensionFunctionType;", "constrainBlock", "o", "(Landroidx/compose/ui/Modifier;Landroidx/constraintlayout/compose/g;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "e", "Landroidx/constraintlayout/compose/ConstraintLayoutScope$a;", "referencesObject", "", PhoneLaunchActivity.TAG, "I", "ChildrenStartIndex", "g", "childId", "Ljava/util/ArrayList;", "h", "Ljava/util/ArrayList;", "childrenRefs", "ConstrainAsModifier", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes.dex */
public final class ConstraintLayoutScope extends AbstractC3668j {

    /* renamed from: i */
    public static final int f20191i = 8;

    /* renamed from: e, reason: from kotlin metadata */
    public C3648a referencesObject;

    /* renamed from: f, reason: from kotlin metadata */
    public final int ChildrenStartIndex;

    /* renamed from: g, reason: from kotlin metadata */
    public int childId = this.ChildrenStartIndex;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<C3662g> childrenRefs = new ArrayList<>();

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B(\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f*\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0019R%\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Landroidx/constraintlayout/compose/ConstraintLayoutScope$ConstrainAsModifier;", "Landroidx/compose/ui/layout/ParentDataModifier;", "Landroidx/compose/ui/platform/s1;", "Landroidx/constraintlayout/compose/g;", "ref", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/f;", "", "Lkotlin/ExtensionFunctionType;", "constrainBlock", "<init>", "(Landroidx/constraintlayout/compose/g;Lkotlin/jvm/functions/Function1;)V", "Ll2/d;", "", "parentData", "Landroidx/constraintlayout/compose/k;", "modifyParentData", "(Ll2/d;Ljava/lang/Object;)Landroidx/constraintlayout/compose/k;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/constraintlayout/compose/g;", "Lkotlin/jvm/functions/Function1;", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    public static final class ConstrainAsModifier extends AbstractC3527s1 implements ParentDataModifier {

        @NotNull
        private final Function1<C3660f, Unit> constrainBlock;

        @NotNull
        private final C3662g ref;

        /* compiled from: InspectableValue.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "<anonymous>", "(Landroidx/compose/ui/platform/r1;)V"}, m122961k = 3, m122962mv = {1, 5, 1})
        /* renamed from: androidx.constraintlayout.compose.ConstraintLayoutScope$ConstrainAsModifier$a */
        public static final class C3647a extends Lambda implements Function1<C3523r1, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f20196d;

            /* renamed from: e */
            public final /* synthetic */ Function1 f20197e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C3647a(C3662g c3662g, Function1 function1) {
                super(1);
                this.f20196d = c3662g;
                this.f20197e = function1;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
                invoke2(c3523r1);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C3523r1 c3523r1) {
                Intrinsics.checkNotNullParameter(c3523r1, "$this$null");
                c3523r1.m15214d("constrainAs");
                c3523r1.getProperties().m15356c("ref", this.f20196d);
                c3523r1.getProperties().m15356c("constrainBlock", this.f20197e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ConstrainAsModifier(@NotNull C3662g ref, @NotNull Function1<? super C3660f, Unit> constrainBlock) {
            super(C3513p1.m15203b() ? new C3647a(ref, constrainBlock) : C3513p1.m15202a());
            Intrinsics.checkNotNullParameter(ref, "ref");
            Intrinsics.checkNotNullParameter(constrainBlock, "constrainBlock");
            this.ref = ref;
            this.constrainBlock = constrainBlock;
        }

        @Override // androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
        public boolean all(@NotNull Function1<? super Modifier.Element, Boolean> function1) {
            return ParentDataModifier.C3285a.m13958a(this, function1);
        }

        @Override // androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
        public boolean any(@NotNull Function1<? super Modifier.Element, Boolean> function1) {
            return ParentDataModifier.C3285a.m13959b(this, function1);
        }

        public boolean equals(Object other) {
            Function1<C3660f, Unit> function1 = this.constrainBlock;
            ConstrainAsModifier constrainAsModifier = other instanceof ConstrainAsModifier ? (ConstrainAsModifier) other : null;
            return Intrinsics.m123810e(function1, constrainAsModifier != null ? constrainAsModifier.constrainBlock : null);
        }

        @Override // androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
        public <R> R foldIn(R r14, @NotNull Function2<? super R, ? super Modifier.Element, ? extends R> function2) {
            return (R) ParentDataModifier.C3285a.m13960c(this, r14, function2);
        }

        @Override // androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
        public <R> R foldOut(R r14, @NotNull Function2<? super Modifier.Element, ? super R, ? extends R> function2) {
            return (R) ParentDataModifier.C3285a.m13961d(this, r14, function2);
        }

        public int hashCode() {
            return this.constrainBlock.hashCode();
        }

        @Override // androidx.compose.p019ui.layout.ParentDataModifier, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
        @NotNull
        public Modifier then(@NotNull Modifier modifier) {
            return ParentDataModifier.C3285a.m13962e(this, modifier);
        }

        @Override // androidx.compose.p019ui.layout.ParentDataModifier
        @NotNull
        public C3670k modifyParentData(@NotNull InterfaceC42755d interfaceC42755d, Object obj) {
            Intrinsics.checkNotNullParameter(interfaceC42755d, "<this>");
            return new C3670k(this.ref, this.constrainBlock);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0004\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0010\u0010\t\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\u0006J\u0010\u0010\n\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u0010\u0010\f\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\f\u0010\u0006J\u0010\u0010\r\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\r\u0010\u0006J\u0010\u0010\u000e\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, m122960d2 = {"Landroidx/constraintlayout/compose/ConstraintLayoutScope$a;", "", "<init>", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;)V", "Landroidx/constraintlayout/compose/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/constraintlayout/compose/g;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: androidx.constraintlayout.compose.ConstraintLayoutScope$a */
    public final class C3648a {

        /* renamed from: a */
        public final /* synthetic */ ConstraintLayoutScope f20198a;

        public C3648a(ConstraintLayoutScope this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f20198a = this$0;
        }

        @NotNull
        /* renamed from: a */
        public final C3662g m15583a() {
            return this.f20198a.m15581p();
        }

        @NotNull
        /* renamed from: b */
        public final C3662g m15584b() {
            return this.f20198a.m15581p();
        }

        @NotNull
        /* renamed from: c */
        public final C3662g m15585c() {
            return this.f20198a.m15581p();
        }

        @NotNull
        /* renamed from: d */
        public final C3662g m15586d() {
            return this.f20198a.m15581p();
        }

        @NotNull
        /* renamed from: e */
        public final C3662g m15587e() {
            return this.f20198a.m15581p();
        }

        @NotNull
        /* renamed from: f */
        public final C3662g m15588f() {
            return this.f20198a.m15581p();
        }

        @NotNull
        /* renamed from: g */
        public final C3662g m15589g() {
            return this.f20198a.m15581p();
        }

        @NotNull
        /* renamed from: h */
        public final C3662g m15590h() {
            return this.f20198a.m15581p();
        }

        @NotNull
        /* renamed from: i */
        public final C3662g m15591i() {
            return this.f20198a.m15581p();
        }
    }

    @PublishedApi
    public ConstraintLayoutScope() {
    }

    @Override // androidx.constraintlayout.compose.AbstractC3668j
    /* renamed from: m */
    public void mo15579m() {
        super.mo15579m();
        this.childId = this.ChildrenStartIndex;
    }

    @NotNull
    /* renamed from: o */
    public final Modifier m15580o(@NotNull Modifier modifier, @NotNull C3662g ref, @NotNull Function1<? super C3660f, Unit> constrainBlock) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(constrainBlock, "constrainBlock");
        return modifier.then(new ConstrainAsModifier(ref, constrainBlock));
    }

    @NotNull
    /* renamed from: p */
    public final C3662g m15581p() {
        ArrayList<C3662g> arrayList = this.childrenRefs;
        int i14 = this.childId;
        this.childId = i14 + 1;
        C3662g c3662g = (C3662g) CollectionsKt.m123365x0(arrayList, i14);
        if (c3662g != null) {
            return c3662g;
        }
        C3662g c3662g2 = new C3662g(Integer.valueOf(this.childId));
        this.childrenRefs.add(c3662g2);
        return c3662g2;
    }

    @NotNull
    /* renamed from: q */
    public final C3648a m15582q() {
        C3648a c3648a = this.referencesObject;
        if (c3648a != null) {
            return c3648a;
        }
        C3648a c3648a2 = new C3648a(this);
        this.referencesObject = c3648a2;
        return c3648a2;
    }
}
