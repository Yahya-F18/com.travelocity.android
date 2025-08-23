package androidx.view;

import androidx.view.InterfaceC4149x;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OnBackPressedDispatcher.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a@\u0010\n\u001a\u00020\u0006*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Landroidx/activity/t;", "Landroidx/lifecycle/x;", "owner", "", "enabled", "Lkotlin/Function1;", "Landroidx/activity/s;", "", "Lkotlin/ExtensionFunctionType;", "onBackPressed", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/activity/t;Landroidx/lifecycle/x;ZLkotlin/jvm/functions/Function1;)Landroidx/activity/s;", "activity_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.activity.v */
/* loaded from: classes.dex */
public final class C1527v {

    /* compiled from: OnBackPressedDispatcher.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"androidx/activity/v$a", "Landroidx/activity/s;", "", "handleOnBackPressed", "()V", "activity_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.activity.v$a */
    public static final class a extends AbstractC1524s {

        /* renamed from: a */
        public final /* synthetic */ Function1<AbstractC1524s, Unit> f7324a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z14, Function1<? super AbstractC1524s, Unit> function1) {
            super(z14);
            this.f7324a = function1;
        }

        @Override // androidx.view.AbstractC1524s
        public void handleOnBackPressed() {
            this.f7324a.invoke(this);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final AbstractC1524s m4822a(@NotNull C1525t c1525t, InterfaceC4149x interfaceC4149x, boolean z14, @NotNull Function1<? super AbstractC1524s, Unit> onBackPressed) {
        Intrinsics.checkNotNullParameter(c1525t, "<this>");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        a aVar = new a(z14, onBackPressed);
        if (interfaceC4149x != null) {
            c1525t.m4805i(interfaceC4149x, aVar);
            return aVar;
        }
        c1525t.m4804h(aVar);
        return aVar;
    }

    /* renamed from: b */
    public static /* synthetic */ AbstractC1524s m4823b(C1525t c1525t, InterfaceC4149x interfaceC4149x, boolean z14, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC4149x = null;
        }
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        return m4822a(c1525t, interfaceC4149x, z14, function1);
    }
}
