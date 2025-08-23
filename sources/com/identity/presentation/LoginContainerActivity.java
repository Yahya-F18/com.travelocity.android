package com.identity.presentation;

import android.content.Intent;
import android.os.Bundle;
import androidx.view.C1514l;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lq3.C45089b;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoginContainerActivity.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m122960d2 = {"Lcom/identity/presentation/LoginContainerActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Companion", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "identity_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class LoginContainerActivity extends Hilt_LoginContainerActivity {
    public static final int $stable = 0;

    @NotNull
    public static final String DEFAULT_VIEW = "default_view";

    @NotNull
    public static final String PAGE_LOCATION = "page_location";

    @NotNull
    public static final String REDIRECT_URL = "redirect_url";

    @NotNull
    public static final String UL_CONTAINER_DEEPLINK_KEY = "ul_container_deeplink_key";

    @Override // com.identity.presentation.Hilt_LoginContainerActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C1514l.m4777b(this, null, null, 3, null);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        C45089b.m142344b(C45089b.m142343a(intent));
    }
}
