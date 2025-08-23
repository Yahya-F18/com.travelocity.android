package androidx.view;

import android.view.View;
import androidx.view.runtime.C4132R;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: ViewTreeLifecycleOwner.android.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Landroid/view/View;", "Landroidx/lifecycle/x;", "lifecycleOwner", "", "b", "(Landroid/view/View;Landroidx/lifecycle/x;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;)Landroidx/lifecycle/x;", "lifecycle-runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
/* renamed from: androidx.lifecycle.j1, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C90393j1 {

    /* compiled from: ViewTreeLifecycleOwner.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroid/view/View;", "currentView", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;)Landroid/view/View;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.lifecycle.j1$a, reason: from Kotlin metadata and collision with other inner class name */
    public static final class C89250a extends Lambda implements Function1<View, View> {

        /* renamed from: d */
        public static final C89250a f22527d = new C89250a();

        public C89250a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke(@NotNull View currentView) {
            Intrinsics.checkNotNullParameter(currentView, "currentView");
            Object parent = currentView.getParent();
            if (parent instanceof View) {
                return (View) parent;
            }
            return null;
        }
    }

    /* compiled from: ViewTreeLifecycleOwner.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroid/view/View;", "viewParent", "Landroidx/lifecycle/x;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;)Landroidx/lifecycle/x;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.lifecycle.j1$b, reason: from Kotlin metadata and collision with other inner class name */
    public static final class C89251b extends Lambda implements Function1<View, InterfaceC4149x> {

        /* renamed from: d */
        public static final C89251b f22528d = new C89251b();

        public C89251b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC4149x invoke(@NotNull View viewParent) {
            Intrinsics.checkNotNullParameter(viewParent, "viewParent");
            Object tag = viewParent.getTag(C4132R.id.view_tree_lifecycle_owner);
            if (tag instanceof InterfaceC4149x) {
                return (InterfaceC4149x) tag;
            }
            return null;
        }
    }

    @JvmName
    /* renamed from: a */
    public static final InterfaceC4149x m18707a(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return (InterfaceC4149x) SequencesKt___SequencesKt.m130141u(SequencesKt___SequencesKt.m130122B(SequencesKt__SequencesKt.m130115i(view, C89250a.f22527d), C89251b.f22528d));
    }

    @JvmName
    /* renamed from: b */
    public static final void m18708b(@NotNull View view, InterfaceC4149x interfaceC4149x) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setTag(C4132R.id.view_tree_lifecycle_owner, interfaceC4149x);
    }
}
