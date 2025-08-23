package com.expedia.bookings.androidcommon.socialshare.providers;

import android.net.Uri;
import aw3.InterfaceC5605i0;
import com.expedia.bookings.androidcommon.socialshare.StateShareParams;
import com.expedia.bookings.androidcommon.socialshare.data.ShareData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: GrowthMobileProvider.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/socialshare/providers/GrowthMobileProvider;", "", "Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;", "screenData", "", "setShareData", "(Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;)V", "Landroid/net/Uri;", "uri", "generateShareableLink", "(Landroid/net/Uri;)V", "onClear", "()V", "Law3/i0;", "Lcom/expedia/bookings/androidcommon/socialshare/StateShareParams;", "getShareState", "()Law3/i0;", "shareState", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface GrowthMobileProvider {
    void generateShareableLink(Uri uri);

    @NotNull
    InterfaceC5605i0<StateShareParams> getShareState();

    void onClear();

    void setShareData(@NotNull ShareData screenData);
}
