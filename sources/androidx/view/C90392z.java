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

/* compiled from: ViewTreeOnBackPressedDispatcherOwner.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Landroid/view/View;", "Landroidx/activity/w;", "onBackPressedDispatcherOwner", "", "b", "(Landroid/view/View;Landroidx/activity/w;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;)Landroidx/activity/w;", "activity_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
/* renamed from: androidx.activity.z, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C90392z {

    /* compiled from: ViewTreeOnBackPressedDispatcherOwner.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroid/view/View;", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;)Landroid/view/View;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.activity.z$a, reason: from Kotlin metadata and collision with other inner class name */
    public static final class C89062a extends Lambda implements Function1<View, View> {

        /* renamed from: d */
        public static final C89062a f7332d = new C89062a();

        public C89062a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke(@NotNull View it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Object parent = it.getParent();
            if (parent instanceof View) {
                return (View) parent;
            }
            return null;
        }
    }

    /* compiled from: ViewTreeOnBackPressedDispatcherOwner.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroid/view/View;", "it", "Landroidx/activity/w;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;)Landroidx/activity/w;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.activity.z$b, reason: from Kotlin metadata and collision with other inner class name */
    public static final class C89063b extends Lambda implements Function1<View, InterfaceC1528w> {

        /* renamed from: d */
        public static final C89063b f7333d = new C89063b();

        public C89063b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1528w invoke(@NotNull View it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Object tag = it.getTag(C1500R.id.view_tree_on_back_pressed_dispatcher_owner);
            if (tag instanceof InterfaceC1528w) {
                return (InterfaceC1528w) tag;
            }
            return null;
        }
    }

    @JvmName
    /* renamed from: a */
    public static final InterfaceC1528w m4833a(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return (InterfaceC1528w) SequencesKt___SequencesKt.m130141u(SequencesKt___SequencesKt.m130122B(SequencesKt__SequencesKt.m130115i(view, C89062a.f7332d), C89063b.f7333d));
    }

    @JvmName
    /* renamed from: b */
    public static final void m4834b(@NotNull View view, @NotNull InterfaceC1528w onBackPressedDispatcherOwner) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onBackPressedDispatcherOwner, "onBackPressedDispatcherOwner");
        view.setTag(C1500R.id.view_tree_on_back_pressed_dispatcher_owner, onBackPressedDispatcherOwner);
    }
}
