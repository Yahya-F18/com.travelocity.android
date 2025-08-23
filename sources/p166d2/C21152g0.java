package p166d2;

import android.os.Build;
import android.view.inputmethod.InputConnection;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: NullableInputConnectionWrapper.android.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Landroid/view/inputmethod/InputConnection;", "delegate", "Lkotlin/Function1;", "Ld2/z;", "", "onConnectionClosed", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/inputmethod/InputConnection;Lkotlin/jvm/functions/Function1;)Ld2/z;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: d2.g0 */
/* loaded from: classes.dex */
public final class C21152g0 {
    @NotNull
    /* renamed from: a */
    public static final InterfaceInputConnectionC21189z m62074a(@NotNull InputConnection inputConnection, @NotNull Function1<? super InterfaceInputConnectionC21189z, Unit> function1) {
        return Build.VERSION.SDK_INT >= 34 ? new C21150f0(inputConnection, function1) : new C21144c0(inputConnection, function1);
    }
}
