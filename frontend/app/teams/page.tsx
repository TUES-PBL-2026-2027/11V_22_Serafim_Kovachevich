import SiteLayout from "@/components/SiteLayout";
import PageHeader from "@/components/PageHeader";
import EmptyState from "@/components/EmptyState";
export default function TeamsPage(){return <SiteLayout><main className="container-page py-12"><PageHeader eyebrow="MAKE THINGS TOGETHER" title="Teams" description="Find collaborators, build a team and enter competitions together." action={<button className="btn-primary">＋ Create a team</button>}/><EmptyState title="Find your people" description="Your teams and invitations will appear here once connected to the teams API."/></main></SiteLayout>}
