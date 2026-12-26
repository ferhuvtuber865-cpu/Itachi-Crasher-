package com.itach.crasher;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

public class WaSender {
    public static void sendToNumber(Context ctx, String number, String payload) {
        String url = "https://wa.me/" + number + "?text=" + Uri.encode(payload);
        Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        i.setPackage("com.whatsapp");
        ctx.startActivity(i);
    }

    public static void sendToGroup(Context ctx, String inviteLink, String payload) {
        Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(inviteLink));
        i.setPackage("com.whatsapp");
        ctx.startActivity(i);
    }
}
