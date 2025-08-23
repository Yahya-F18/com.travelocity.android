package yq3;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONArray;

/* renamed from: yq3.v */
/* loaded from: classes11.dex */
public class C85976v extends RecyclerView.AbstractC4670h<a> {

    /* renamed from: d */
    public JSONArray f354627d;

    /* renamed from: e */
    public String f354628e;

    /* renamed from: yq3.v$a */
    public static class a extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public TextView f354629d;

        public a(View view) {
            super(view);
            this.f354629d = (TextView) view.findViewById(C19617R.id.tv_vd_purpose_item);
        }
    }

    public C85976v(@NonNull JSONArray jSONArray, @NonNull String str) {
        this.f354627d = jSONArray;
        this.f354628e = str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.f354627d.length();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NonNull RecyclerView.AbstractC4667e0 abstractC4667e0, int i14) {
        a aVar = (a) abstractC4667e0;
        aVar.setIsRecyclable(false);
        try {
            aVar.f354629d.setText(this.f354627d.getJSONObject(aVar.getAdapterPosition()).getString("name"));
            aVar.f354629d.setTextColor(Color.parseColor(this.f354628e));
            TextView textView = aVar.f354629d;
            String str = this.f354628e;
            for (Drawable drawable : textView.getCompoundDrawables()) {
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(Color.parseColor(str), PorterDuff.Mode.SRC_IN));
                }
            }
        } catch (Exception e14) {
            OTLogger.m55341a(6, "OneTrust", "error while rendering purpose items in Vendor detail screen " + e14.getMessage());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NonNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i14) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(C19617R.layout.ot_tv_vendor_details_purpose_item, viewGroup, false));
    }
}
