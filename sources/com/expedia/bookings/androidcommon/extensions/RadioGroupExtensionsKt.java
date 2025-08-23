package com.expedia.bookings.androidcommon.extensions;

import android.widget.RadioGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.InterfaceC80856x;

/* compiled from: RadioGroupExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroid/widget/RadioGroup;", "Lws3/x;", "", "observer", "", "subscribeOnCheckChanged", "(Landroid/widget/RadioGroup;Lws3/x;)V", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class RadioGroupExtensionsKt {
    public static final void subscribeOnCheckChanged(@NotNull RadioGroup radioGroup, @NotNull final InterfaceC80856x<Integer> observer) {
        Intrinsics.checkNotNullParameter(radioGroup, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.expedia.bookings.androidcommon.extensions.f
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup2, int i14) {
                RadioGroupExtensionsKt.subscribeOnCheckChanged$lambda$0(observer, radioGroup2, i14);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeOnCheckChanged$lambda$0(InterfaceC80856x interfaceC80856x, RadioGroup radioGroup, int i14) {
        interfaceC80856x.onNext(Integer.valueOf(i14));
    }
}
