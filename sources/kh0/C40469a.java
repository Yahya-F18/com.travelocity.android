package kh0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vh0.ActionEvent;

/* compiled from: ActionTypeInteractionValidator.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lkh0/a;", "Lkh0/b;", "<init>", "()V", "Lkh0/d;", "context", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkh0/d;)Z", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: kh0.a */
/* loaded from: classes17.dex */
public final class C40469a implements InterfaceC40470b {

    /* renamed from: b */
    @NotNull
    public static final Set<ActionEvent.d> f157419b = C41081x.m123634j(ActionEvent.d.TAP, ActionEvent.d.SWIPE, ActionEvent.d.CLICK, ActionEvent.d.BACK);

    @Override // kh0.InterfaceC40470b
    /* renamed from: a */
    public boolean mo121499a(@NotNull InternalInteractionContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return f157419b.contains(context.getActionType());
    }
}
