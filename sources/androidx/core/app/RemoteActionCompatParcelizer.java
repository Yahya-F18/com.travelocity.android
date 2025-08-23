package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(VersionedParcel versionedParcel) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f21018a = (IconCompat) versionedParcel.m23150v(remoteActionCompat.f21018a, 1);
        remoteActionCompat.f21019b = versionedParcel.m23140l(remoteActionCompat.f21019b, 2);
        remoteActionCompat.f21020c = versionedParcel.m23140l(remoteActionCompat.f21020c, 3);
        remoteActionCompat.f21021d = (PendingIntent) versionedParcel.m23146r(remoteActionCompat.f21021d, 4);
        remoteActionCompat.f21022e = versionedParcel.m23136h(remoteActionCompat.f21022e, 5);
        remoteActionCompat.f21023f = versionedParcel.m23136h(remoteActionCompat.f21023f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, VersionedParcel versionedParcel) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        versionedParcel.m23152x(false, false);
        versionedParcel.m23127M(remoteActionCompat.f21018a, 1);
        versionedParcel.m23118D(remoteActionCompat.f21019b, 2);
        versionedParcel.m23118D(remoteActionCompat.f21020c, 3);
        versionedParcel.m23122H(remoteActionCompat.f21021d, 4);
        versionedParcel.m23154z(remoteActionCompat.f21022e, 5);
        versionedParcel.m23154z(remoteActionCompat.f21023f, 6);
    }
}
