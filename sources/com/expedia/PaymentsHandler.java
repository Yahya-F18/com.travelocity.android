package com.expedia;

import android.net.Uri;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import java.net.URL;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ur1.InterfaceC76255b;
import wt2.C80866a;

/* compiled from: PaymentsHandler.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/PaymentsHandler;", "", "Lur1/b$k;", "action", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "wrapper", "", "handle", "(Lur1/b$k;Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;)V", "Ljava/net/URL;", "url", "Landroid/net/Uri;", "parseInboxDeeplink", "(Ljava/net/URL;)Landroid/net/Uri;", "Lwt2/a;", "getIntentLauncher", "()Lwt2/a;", "intentLauncher", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface PaymentsHandler {
    @NotNull
    C80866a getIntentLauncher();

    void handle(@NotNull InterfaceC76255b.k action, @NotNull INavUtilsWrapper wrapper);

    @NotNull
    Uri parseInboxDeeplink(URL url);
}
