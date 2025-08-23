package p423m3;

import android.app.Activity;
import android.view.DragAndDropPermissions;
import android.view.DragEvent;
import androidx.annotation.NonNull;

/* compiled from: DragAndDropPermissionsCompat.java */
/* renamed from: m3.r */
/* loaded from: classes.dex */
public final class C46081r {

    /* renamed from: a */
    public final DragAndDropPermissions f185046a;

    /* compiled from: DragAndDropPermissionsCompat.java */
    /* renamed from: m3.r$a */
    public static class a {
        /* renamed from: a */
        public static void m145385a(DragAndDropPermissions dragAndDropPermissions) {
            dragAndDropPermissions.release();
        }

        /* renamed from: b */
        public static DragAndDropPermissions m145386b(Activity activity, DragEvent dragEvent) {
            return activity.requestDragAndDropPermissions(dragEvent);
        }
    }

    public C46081r(DragAndDropPermissions dragAndDropPermissions) {
        this.f185046a = dragAndDropPermissions;
    }

    /* renamed from: a */
    public static C46081r m145384a(@NonNull Activity activity, @NonNull DragEvent dragEvent) {
        DragAndDropPermissions dragAndDropPermissionsM145386b = a.m145386b(activity, dragEvent);
        if (dragAndDropPermissionsM145386b != null) {
            return new C46081r(dragAndDropPermissionsM145386b);
        }
        return null;
    }
}
