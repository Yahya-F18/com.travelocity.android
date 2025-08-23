package com.expedia.bookings.androidcommon.extensions;

import android.content.res.Resources;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import zs3.InterfaceC88517g;

/* compiled from: UDSFormFieldExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a1\u0010\b\u001a\u00020\u0007*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/eg/android/ui/components/input/UDSFormField;", "Lws3/q;", "", "observable", "", "errorMessageId", "rightDrawableId", "", "subscribeMaterialFormsError", "(Lcom/eg/android/ui/components/input/UDSFormField;Lws3/q;II)V", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSFormFieldExtensionsKt {
    public static final void subscribeMaterialFormsError(@NotNull final UDSFormField uDSFormField, @NotNull AbstractC80849q<Boolean> observable, final int i14, final int i15) {
        Intrinsics.checkNotNullParameter(uDSFormField, "<this>");
        Intrinsics.checkNotNullParameter(observable, "observable");
        observable.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.extensions.UDSFormFieldExtensionsKt.subscribeMaterialFormsError.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean hasError) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(hasError, "hasError");
                uDSFormField.setRightDrawable(i15);
                String string = uDSFormField.getContext().getResources().getString(i14);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                uDSFormField.setError(hasError.booleanValue(), string);
            }
        });
    }

    public static /* synthetic */ void subscribeMaterialFormsError$default(UDSFormField uDSFormField, AbstractC80849q abstractC80849q, int i14, int i15, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            i15 = 0;
        }
        subscribeMaterialFormsError(uDSFormField, abstractC80849q, i14, i15);
    }
}
