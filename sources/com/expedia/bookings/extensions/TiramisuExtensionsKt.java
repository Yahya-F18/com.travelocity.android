package com.expedia.bookings.extensions;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TiramisuExtensions.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0086\b¢\u0006\u0002\u0010\u0006\u001a'\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00010\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\t*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0086\b\u001a(\u0010\n\u001a\u0004\u0018\u0001H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\t*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0086\b¢\u0006\u0002\u0010\u000b\u001a(\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0086\b¢\u0006\u0002\u0010\r\u001a(\u0010\n\u001a\u0004\u0018\u0001H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\t*\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0086\b¢\u0006\u0002\u0010\u000e\u001a,\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0010\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\t*\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0086\b¢\u0006\u0002\u0010\u0011\u001a\u0018\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\b*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0003\u001a\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u0013*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0003\u001a\u0012\u0010\u0017\u001a\u00020\u0018*\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0005\u001a\u0012\u0010\u001a\u001a\u00020\u001b*\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0005¨\u0006\u001c"}, m122960d2 = {"getSerializableWrapper", "Type", "Ljava/io/Serializable;", "Landroid/content/Intent;", Element.JSON_PROPERTY_KEY, "", "(Landroid/content/Intent;Ljava/lang/String;)Ljava/io/Serializable;", "getParcelableArrayListWrapper", "", "Landroid/os/Parcelable;", "getParcelableWrapper", "(Landroid/content/Intent;Ljava/lang/String;)Landroid/os/Parcelable;", "Landroid/os/Bundle;", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/io/Serializable;", "(Landroid/os/Bundle;Ljava/lang/String;)Landroid/os/Parcelable;", "getParcelableArrayWrapper", "", "(Landroid/os/Bundle;Ljava/lang/String;)[Landroid/os/Parcelable;", "queryIntentActivitiesWrapper", "Landroid/content/pm/ResolveInfo;", "Landroid/content/pm/PackageManager;", CancelUrlParams.intent, "resolveServiceWrapper", "applicationInfoWrapper", "Landroid/content/pm/ApplicationInfo;", "packageName", "packageInfoWrapper", "Landroid/content/pm/PackageInfo;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TiramisuExtensionsKt {
    @NotNull
    public static final ApplicationInfo applicationInfoWrapper(@NotNull PackageManager packageManager, @NotNull String packageName) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(packageManager, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (Build.VERSION.SDK_INT >= 33) {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(packageName, PackageManager.ApplicationInfoFlags.of(0L));
            Intrinsics.m123812g(applicationInfo);
            return applicationInfo;
        }
        ApplicationInfo applicationInfo2 = packageManager.getApplicationInfo(packageName, 0);
        Intrinsics.m123812g(applicationInfo2);
        return applicationInfo2;
    }

    public static final /* synthetic */ <Type extends Parcelable> List<Type> getParcelableArrayListWrapper(Intent intent, String key) {
        ArrayList parcelableArrayListExtra;
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (Build.VERSION.SDK_INT >= 33) {
            Intrinsics.m123818m(4, "Type");
            parcelableArrayListExtra = intent.getParcelableArrayListExtra(key, Parcelable.class);
        } else {
            parcelableArrayListExtra = intent.getParcelableArrayListExtra(key);
        }
        List<Type> listQ1 = parcelableArrayListExtra != null ? CollectionsKt.m123352q1(parcelableArrayListExtra) : null;
        return listQ1 == null ? C41063f.m123527n() : listQ1;
    }

    public static final /* synthetic */ <Type extends Parcelable> Type[] getParcelableArrayWrapper(Bundle bundle, String key) {
        Parcelable[] parcelableArr;
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (Build.VERSION.SDK_INT >= 33) {
            Intrinsics.m123818m(4, "Type");
            parcelableArr = (Parcelable[]) bundle.getParcelableArray(key, Parcelable.class);
        } else {
            Parcelable[] parcelableArray = bundle.getParcelableArray(key);
            parcelableArr = parcelableArray != null ? parcelableArray : null;
        }
        if (parcelableArr != null) {
            return (Type[]) parcelableArr;
        }
        Intrinsics.m123818m(0, "Type");
        return (Type[]) new Parcelable[0];
    }

    public static final /* synthetic */ <Type extends Parcelable> Type getParcelableWrapper(Intent intent, String key) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (Build.VERSION.SDK_INT >= 33) {
            Intrinsics.m123818m(4, "Type");
            return (Type) intent.getParcelableExtra(key, Parcelable.class);
        }
        Type type = (Type) intent.getParcelableExtra(key);
        Intrinsics.m123818m(2, "Type");
        return type;
    }

    public static final /* synthetic */ <Type extends Serializable> Type getSerializableWrapper(Intent intent, String key) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (Build.VERSION.SDK_INT >= 33) {
            Intrinsics.m123818m(4, "Type");
            return (Type) intent.getSerializableExtra(key, Serializable.class);
        }
        Type type = (Type) intent.getSerializableExtra(key);
        Intrinsics.m123818m(2, "Type");
        return type;
    }

    @NotNull
    public static final PackageInfo packageInfoWrapper(@NotNull PackageManager packageManager, @NotNull String packageName) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(packageManager, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (Build.VERSION.SDK_INT >= 33) {
            PackageInfo packageInfo = packageManager.getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(0L));
            Intrinsics.m123812g(packageInfo);
            return packageInfo;
        }
        PackageInfo packageInfo2 = packageManager.getPackageInfo(packageName, 0);
        Intrinsics.m123812g(packageInfo2);
        return packageInfo2;
    }

    @NotNull
    public static final List<ResolveInfo> queryIntentActivitiesWrapper(@NotNull PackageManager packageManager, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(packageManager, "<this>");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Build.VERSION.SDK_INT >= 33) {
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(0L));
            Intrinsics.m123812g(listQueryIntentActivities);
            return listQueryIntentActivities;
        }
        List<ResolveInfo> listQueryIntentActivities2 = packageManager.queryIntentActivities(intent, 0);
        Intrinsics.m123812g(listQueryIntentActivities2);
        return listQueryIntentActivities2;
    }

    public static final ResolveInfo resolveServiceWrapper(@NotNull PackageManager packageManager, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(packageManager, "<this>");
        Intrinsics.checkNotNullParameter(intent, "intent");
        return Build.VERSION.SDK_INT >= 33 ? packageManager.resolveService(intent, PackageManager.ResolveInfoFlags.of(0L)) : packageManager.resolveService(intent, 0);
    }

    public static final /* synthetic */ <Type extends Parcelable> Type getParcelableWrapper(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (Build.VERSION.SDK_INT >= 33) {
            Intrinsics.m123818m(4, "Type");
            return (Type) bundle.getParcelable(key, Parcelable.class);
        }
        Type type = (Type) bundle.getParcelable(key);
        Intrinsics.m123818m(2, "Type");
        return type;
    }

    public static final /* synthetic */ <Type extends Serializable> Type getSerializableWrapper(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (Build.VERSION.SDK_INT >= 33) {
            Intrinsics.m123818m(4, "Type");
            return (Type) bundle.getSerializable(key, Serializable.class);
        }
        Type type = (Type) bundle.getSerializable(key);
        Intrinsics.m123818m(2, "Type");
        return type;
    }
}
