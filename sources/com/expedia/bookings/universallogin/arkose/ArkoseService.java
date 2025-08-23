package com.expedia.bookings.universallogin.arkose;

import androidx.appcompat.app.AppCompatActivity;
import e23.AbstractC23885a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArkoseService.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JG\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/arkose/ArkoseService;", "", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "", "siteKey", "Lkotlin/Function1;", "", "onSuccess", "Le23/a;", "onFailure", "verifyWithCaptcha", "(Landroidx/appcompat/app/AppCompatActivity;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ArkoseService {
    void verifyWithCaptcha(@NotNull AppCompatActivity activity, @NotNull String siteKey, @NotNull Function1<? super String, Unit> onSuccess, @NotNull Function1<? super AbstractC23885a, Unit> onFailure);
}
