package pq3;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;

/* renamed from: pq3.l */
/* loaded from: classes11.dex */
public class C60888l implements InterfaceC60885i {
    @Override // pq3.InterfaceC60885i
    /* renamed from: a */
    public String mo55076a() {
        return "205cd9";
    }

    @Override // pq3.InterfaceC60885i
    /* renamed from: b */
    public void mo55079b(Context context, C60886j c60886j) {
        Display display;
        String str;
        try {
            display = ((DisplayManager) context.getSystemService(LayoutGridElement.JSON_PROPERTY_DISPLAY)).getDisplay(0);
        } catch (UnsupportedOperationException unused) {
            display = null;
        }
        if (display == null) {
            return;
        }
        int rotation = display.getRotation();
        if (rotation == 0) {
            str = "PORTRAIT";
        } else if (rotation == 2) {
            str = "UPSIDEDOWN";
        } else {
            if (rotation != 1) {
                if (rotation == 3) {
                    str = "RIGHT";
                }
                c60886j.f242406a.put("RES", display.getWidth() + "X" + display.getHeight());
            }
            str = "LEFT";
        }
        c60886j.f242406a.put("DOR", str);
        c60886j.f242406a.put("RES", display.getWidth() + "X" + display.getHeight());
    }
}
