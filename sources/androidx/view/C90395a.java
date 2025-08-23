package androidx.view;

import android.view.View;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import p695w7.InterfaceC78944e;

/* compiled from: ViewTreeSavedStateRegistryOwner.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Landroid/view/View;", "Lw7/e;", "owner", "", "b", "(Landroid/view/View;Lw7/e;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;)Lw7/e;", "savedstate_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
/* renamed from: androidx.savedstate.a, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C90395a {

    /* compiled from: ViewTreeSavedStateRegistryOwner.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroid/view/View;", "view", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;)Landroid/view/View;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.savedstate.a$a, reason: from Kotlin metadata and collision with other inner class name */
    public static final class C89275a extends Lambda implements Function1<View, View> {

        /* renamed from: d */
        public static final C89275a f26288d = new C89275a();

        public C89275a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            Object parent = view.getParent();
            if (parent instanceof View) {
                return (View) parent;
            }
            return null;
        }
    }

    /* compiled from: ViewTreeSavedStateRegistryOwner.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroid/view/View;", "view", "Lw7/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;)Lw7/e;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.savedstate.a$b, reason: from Kotlin metadata and collision with other inner class name */
    public static final class C89276b extends Lambda implements Function1<View, InterfaceC78944e> {

        /* renamed from: d */
        public static final C89276b f26289d = new C89276b();

        public C89276b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC78944e invoke(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            Object tag = view.getTag(C4761R.id.view_tree_saved_state_registry_owner);
            if (tag instanceof InterfaceC78944e) {
                return (InterfaceC78944e) tag;
            }
            return null;
        }
    }

    @JvmName
    /* renamed from: a */
    public static final InterfaceC78944e m22833a(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return (InterfaceC78944e) SequencesKt___SequencesKt.m130141u(SequencesKt___SequencesKt.m130122B(SequencesKt__SequencesKt.m130115i(view, C89275a.f26288d), C89276b.f26289d));
    }

    @JvmName
    /* renamed from: b */
    public static final void m22834b(@NotNull View view, InterfaceC78944e interfaceC78944e) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setTag(C4761R.id.view_tree_saved_state_registry_owner, interfaceC78944e);
    }
}
