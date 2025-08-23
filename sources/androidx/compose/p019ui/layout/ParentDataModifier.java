package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.Modifier;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;

/* compiled from: ParentDataModifier.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u0004\u0018\u00010\u0003*\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/ParentDataModifier;", "Landroidx/compose/ui/Modifier$Element;", "Ll2/d;", "", "parentData", "modifyParentData", "(Ll2/d;Ljava/lang/Object;)Ljava/lang/Object;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public interface ParentDataModifier extends Modifier.Element {

    /* compiled from: ParentDataModifier.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.layout.ParentDataModifier$a */
    public static final class C3285a {
        @Deprecated
        /* renamed from: a */
        public static boolean m13958a(@NotNull ParentDataModifier parentDataModifier, @NotNull Function1<? super Modifier.Element, Boolean> function1) {
            return ParentDataModifier.super.all(function1);
        }

        @Deprecated
        /* renamed from: b */
        public static boolean m13959b(@NotNull ParentDataModifier parentDataModifier, @NotNull Function1<? super Modifier.Element, Boolean> function1) {
            return ParentDataModifier.super.any(function1);
        }

        @Deprecated
        /* renamed from: c */
        public static <R> R m13960c(@NotNull ParentDataModifier parentDataModifier, R r14, @NotNull Function2<? super R, ? super Modifier.Element, ? extends R> function2) {
            return (R) ParentDataModifier.super.foldIn(r14, function2);
        }

        @Deprecated
        /* renamed from: d */
        public static <R> R m13961d(@NotNull ParentDataModifier parentDataModifier, R r14, @NotNull Function2<? super Modifier.Element, ? super R, ? extends R> function2) {
            return (R) ParentDataModifier.super.foldOut(r14, function2);
        }

        @Deprecated
        @NotNull
        /* renamed from: e */
        public static Modifier m13962e(@NotNull ParentDataModifier parentDataModifier, @NotNull Modifier modifier) {
            return ParentDataModifier.super.then(modifier);
        }
    }

    Object modifyParentData(@NotNull InterfaceC42755d interfaceC42755d, Object obj);

    @Override // androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    /* bridge */ /* synthetic */ default Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }
}
