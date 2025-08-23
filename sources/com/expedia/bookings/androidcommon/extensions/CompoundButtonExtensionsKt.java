package com.expedia.bookings.androidcommon.extensions;

import android.view.View;
import android.widget.CompoundButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.InterfaceC80856x;

/* compiled from: CompoundButtonExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u0007\u001a\u00020\u0004*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m122960d2 = {"Landroid/widget/CompoundButton;", "Lws3/x;", "", "observer", "", "subscribeOnClick", "(Landroid/widget/CompoundButton;Lws3/x;)V", "subscribeOnCheckChanged", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CompoundButtonExtensionsKt {
    public static final void subscribeOnCheckChanged(@NotNull CompoundButton compoundButton, @NotNull final InterfaceC80856x<Boolean> observer) {
        Intrinsics.checkNotNullParameter(compoundButton, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        compoundButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.expedia.bookings.androidcommon.extensions.b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton2, boolean z14) {
                CompoundButtonExtensionsKt.subscribeOnCheckChanged$lambda$1(observer, compoundButton2, z14);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeOnCheckChanged$lambda$1(InterfaceC80856x interfaceC80856x, CompoundButton compoundButton, boolean z14) {
        interfaceC80856x.onNext(Boolean.valueOf(z14));
    }

    public static final void subscribeOnClick(@NotNull final CompoundButton compoundButton, @NotNull final InterfaceC80856x<Boolean> observer) {
        Intrinsics.checkNotNullParameter(compoundButton, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        compoundButton.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.extensions.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CompoundButtonExtensionsKt.subscribeOnClick$lambda$0(observer, compoundButton, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeOnClick$lambda$0(InterfaceC80856x interfaceC80856x, CompoundButton compoundButton, View view) {
        interfaceC80856x.onNext(Boolean.valueOf(compoundButton.isChecked()));
    }
}
